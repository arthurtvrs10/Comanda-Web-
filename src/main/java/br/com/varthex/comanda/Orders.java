package br.com.varthex.comanda;
import java.math.*;
import java.util.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

@Service
public class Orders {
 private final JdbcTemplate db;
 public Orders(JdbcTemplate db){this.db=db;}
 public record Line(@NotNull UUID product,@Min(1) @Max(100) int quantity,@Min(0) @Max(50000) int grams,@NotNull @Size(max=30) List<@NotBlank @Size(max=60) String> exclusions){}
 public record Create(@NotNull UUID id,@NotBlank @Size(max=80) String reference,@NotEmpty @Size(max=50) List<@NotNull @Valid Line> items){}
 public record Change(@Min(1) int version,@NotBlank String action,@Size(max=500) String reason,@NotNull List<UUID> checkedItems){}
 public record Edit(@Min(1) int version,@NotNull UUID item,@NotNull @Size(max=30) List<@NotBlank @Size(max=60) String> exclusions,@NotBlank @Size(max=500) String reason){}
 public record Payment(@NotNull UUID id,@NotBlank String method,@NotNull @DecimalMin("0.01") @Digits(integer=9,fraction=2) BigDecimal amount,@NotNull @DecimalMin("0.01") @Digits(integer=9,fraction=2) BigDecimal tendered){}
 static void require(boolean ok,String message){if(!ok)throw new ResponseStatusException(HttpStatus.CONFLICT,message);}
 public Map<String,Object> get(UUID id){
  var rows=db.queryForList("select * from sale_order where id=?",id);
  if(rows.isEmpty())throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Pedido não encontrado");
  var o=new LinkedHashMap<>(rows.getFirst());
  o.put("items",db.queryForList("select * from order_item where order_id=? order by name,id",id));
  o.put("receipts",db.queryForList("select * from receipt where order_id=? order by created_at,id",id));
  o.put("paid",paid(id)); o.put("fiscal","Não integrado; usar emissor existente"); return o;
 }
 public List<Map<String,Object>> list(){return db.queryForList("select id from sale_order where state not in ('DELIVERED','CANCELLED') or id in (select id from sale_order where state in ('DELIVERED','CANCELLED') order by created_at desc limit 200) order by created_at desc").stream().map(r->get((UUID)r.get("id"))).toList();}
 private BigDecimal paid(UUID id){return db.queryForObject("select coalesce(sum(amount),0) from receipt where order_id=?",BigDecimal.class,id);}
 private String hash(Create request){try{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(request.toString().getBytes(StandardCharsets.UTF_8)));}catch(Exception ex){throw new IllegalStateException(ex);}}
 private void shopLock(){db.queryForObject("select id from shop where id=1 for update",Integer.class);}
 private Map<String,Object> lock(UUID id){var r=db.queryForList("select * from sale_order where id=? for update",id); if(r.isEmpty())throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Pedido não encontrado");return r.getFirst();}
 void audit(UUID id,String action,String actor,String detail){db.update("insert into audit_event(id,order_id,action,author,detail) values(?,?,?,?,?)",UUID.randomUUID(),id,action,actor,detail);}
 @Transactional public Map<String,Object> create(Create req,String actor){
  shopLock(); String fingerprint=hash(req);
  var old=db.queryForList("select request_hash from sale_order where id=?",req.id());
  if(!old.isEmpty()){require(old.getFirst().get("request_hash").equals(fingerprint),"Identificador reutilizado com conteúdo diferente");return get(req.id());}
  BigDecimal total=BigDecimal.ZERO; boolean preparation=false;
  List<Object[]> items=new ArrayList<>();
  for(Line l:req.items()){
   var rows=db.queryForList("select * from catalog where id=? and active=true",l.product());
   require(!rows.isEmpty(),"Produto indisponível"); var p=rows.getFirst(); String mode=(String)p.get("mode");
   require(mode.equals("KG")?l.grams()>0&&l.quantity()==1:l.grams()==0,"Por kg: informe gramas líquidas e quantidade 1. Outros itens: peso zero.");
   checkExclusions((String)p.get("ingredients"),l.exclusions());
   require(mode.equals("FIXED")||l.exclusions().isEmpty(),"Exclusões são para marmitas montadas pela equipe");
   BigDecimal price=(BigDecimal)p.get("price");
   BigDecimal sub=price.multiply(mode.equals("KG")?BigDecimal.valueOf(l.grams(),3):BigDecimal.valueOf(l.quantity())).setScale(2,RoundingMode.HALF_UP);
   require(sub.signum()>0,"Peso resulta em valor inferior a um centavo"); total=total.add(sub); preparation|=mode.equals("FIXED");
   items.add(new Object[]{UUID.randomUUID(),req.id(),l.product(),p.get("name"),mode,price,l.quantity(),l.grams(),String.join(", ",new TreeSet<>(l.exclusions())),sub});
  }
  require(total.compareTo(new BigDecimal("999999999.99"))<=0,"Pedido excede limite de valor");
  db.update("insert into sale_order(id,shop_id,reference,state,total,author,request_hash) values(?,1,?,?,?,?,?)",req.id(),req.reference(),preparation?"NEW":"READY",total,actor,fingerprint);
  for(Object[] line:items)db.update("insert into order_item(id,order_id,product_id,name,mode,price,quantity,grams,excluded,subtotal) values(?,?,?,?,?,?,?,?,?,?)",line);
  audit(req.id(),"CREATED",actor,"Pedido registrado; peso informado manualmente quando aplicável");return get(req.id());
 }
 private void checkExclusions(String ingredients,List<String> exclusions){
  var allowed=Arrays.stream(ingredients.split(",")).map(String::trim).filter(s->!s.isBlank()).toList();
  require(allowed.containsAll(exclusions),"Exclusão não pertence à composição cadastrada");
 }
 @Transactional public Map<String,Object> edit(UUID id,Edit req,String actor){
  var o=lock(id); require(((Number)o.get("version")).intValue()==req.version(),"Pedido atualizado por outra pessoa. Recarregue.");
  require(!List.of("DELIVERED","CANCELLED").contains(o.get("state")),"Pedido encerrado");
  var rows=db.queryForList("select * from order_item where id=? and order_id=? and mode='FIXED'",req.item(),id);
  require(!rows.isEmpty(),"Item de montagem não encontrado");
  var item=rows.getFirst(); String ingredients=db.queryForObject("select ingredients from catalog where id=?",String.class,item.get("product_id"));
  checkExclusions(ingredients,req.exclusions());
  db.update("update order_item set excluded=? where id=?",String.join(", ",new TreeSet<>(req.exclusions())),req.item());
  db.update("update sale_order set state='NEW',version=version+1,acknowledged=0 where id=?",id);
  audit(id,"EXCLUSIONS_CHANGED",actor,"Antes: "+item.get("excluded")+"; depois: "+req.exclusions()+"; motivo: "+req.reason());return get(id);
 }
 @Transactional public Map<String,Object> change(UUID id,Change req,String actor,boolean owner){
  var o=lock(id); int version=((Number)o.get("version")).intValue(); String state=(String)o.get("state");
  require(version==req.version(),"Pedido atualizado por outra pessoa. Recarregue.");
  require(!List.of("DELIVERED","CANCELLED").contains(state),"Pedido encerrado");
  String next;
  switch(req.action()){
   case "START" -> {require(state.equals("NEW"),"Pedido não está aguardando montagem");next="PREPARING";}
   case "READY" -> {require(state.equals("PREPARING")&&((Number)o.get("acknowledged")).intValue()==version,"Confirme a versão atual antes de finalizar");next="READY";}
   case "DELIVER" -> {
    require(state.equals("READY"),"Pedido ainda não está pronto");
    Set<UUID> expected=new HashSet<>(db.queryForList("select id from order_item where order_id=?",UUID.class,id));
    require(expected.equals(new HashSet<>(req.checkedItems())),"Confira todos os itens, inclusive bebidas");
    boolean fullyPaid=paid(id).compareTo((BigDecimal)o.get("total"))>=0;
    require(fullyPaid||(owner&&req.reason()!=null&&!req.reason().isBlank()),"Entrega sem pagamento exige proprietário e justificativa");next="DELIVERED";
   }
   case "CANCEL" -> {require(owner&&req.reason()!=null&&!req.reason().isBlank(),"Cancelamento exige proprietário e motivo");require(paid(id).signum()==0,"Pedido com recebimento exige estorno conciliado; não disponível nesta versão");next="CANCELLED";}
   default -> throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Ação desconhecida");
  }
  int ack=req.action().equals("START")?version+1:((Number)o.get("acknowledged")).intValue();
  db.update("update sale_order set state=?,version=version+1,acknowledged=? where id=?",next,ack,id);
  audit(id,req.action(),actor,"Versão "+version+"; motivo: "+Objects.toString(req.reason(),"")+"; itens: "+req.checkedItems());return get(id);
 }
 @Transactional public Map<String,Object> pay(UUID id,Payment req,String actor){
  shopLock(); var o=lock(id); var old=db.queryForList("select * from receipt where id=?",req.id());
  if(!old.isEmpty()){var r=old.getFirst();require(r.get("order_id").equals(id)&&r.get("method").equals(req.method())&&((BigDecimal)r.get("amount")).compareTo(req.amount())==0&&((BigDecimal)r.get("tendered")).compareTo(req.tendered())==0,"Identificador de recebimento reutilizado");return get(id);}
  require(!o.get("state").equals("CANCELLED"),"Pedido cancelado");
  require(Set.of("CASH","PIX","CARD").contains(req.method()),"Método inválido");
  require(req.tendered().compareTo(req.amount())>=0,"Valor entregue menor que o recebido");
  require(req.method().equals("CASH")||req.tendered().compareTo(req.amount())==0,"Troco somente em dinheiro");
  require(paid(id).add(req.amount()).compareTo((BigDecimal)o.get("total"))<=0,"Recebimento excede saldo do pedido");
  var shifts=db.queryForList("select id from cash_shift where closed_at is null");
  require(shifts.size()==1,"Abra um turno antes de registrar recebimentos");
  db.update("insert into receipt(id,order_id,method,amount,tendered,author,shift_id) values(?,?,?,?,?,?,?)",req.id(),id,req.method(),req.amount(),req.tendered(),actor,shifts.getFirst().get("id"));
  audit(id,"PAYMENT_DECLARED",actor,req.method()+" "+req.amount()+"; troco "+req.tendered().subtract(req.amount()));return get(id);
 }
}
