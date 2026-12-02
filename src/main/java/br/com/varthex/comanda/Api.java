package br.com.varthex.comanda;
import java.util.*;
import java.math.*;
import java.time.LocalDate;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

@RestController @RequestMapping("/api")
public class Api {
 private final Orders orders; private final JdbcTemplate db; private final PasswordEncoder encoder;
 public Api(Orders orders,JdbcTemplate db,PasswordEncoder encoder){this.orders=orders;this.db=db;this.encoder=encoder;}
 private boolean owner(Authentication a){return a.getAuthorities().stream().anyMatch(r->r.getAuthority().equals("ROLE_OWNER"));}
 private void allow(Authentication a,String... roles){if(!owner(a)&&a.getAuthorities().stream().noneMatch(r->Arrays.asList(roles).contains(r.getAuthority().replace("ROLE_",""))))throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Sua funÃ§Ã£o nÃ£o permite esta operaÃ§Ã£o");}
 @GetMapping("/session") Map<String,Object> session(Authentication a,CsrfToken token){return Map.of("username",a.getName(),"roles",a.getAuthorities(),"csrf",token.getToken(),"csrfHeader",token.getHeaderName());}
 @GetMapping("/catalog") Object catalog(){return db.queryForList("select * from catalog where active=true order by name");}
 public record Product(@NotBlank @Size(max=120) String name,@Pattern(regexp="FIXED|KG|DRINK") @NotNull String mode,@NotNull @DecimalMin("0.01") @Digits(integer=7,fraction=2) BigDecimal price,@NotNull @Size(max=1000) String ingredients){}
 @PostMapping("/catalog") @Transactional Object product(@Valid @RequestBody Product p,Authentication a){allow(a);UUID id=UUID.randomUUID();db.update("insert into catalog(id,name,mode,price,ingredients) values(?,?,?,?,?)",id,p.name(),p.mode(),p.price(),p.ingredients());orders.audit(null,"CATALOG_CREATED",a.getName(),id+" "+p.name());return Map.of("id",id);}
 @GetMapping("/orders") Object list(){return orders.list();}
 @GetMapping("/orders/{id}") Object get(@PathVariable UUID id){return orders.get(id);}
 @PostMapping("/orders") Object create(@Valid @RequestBody Orders.Create req,Authentication a){allow(a,"CASHIER");return orders.create(req,a.getName());}
 @PostMapping("/orders/{id}/action") Object change(@PathVariable UUID id,@Valid @RequestBody Orders.Change req,Authentication a){
  if(Set.of("START","READY").contains(req.action()))allow(a,"KITCHEN");else if(req.action().equals("DELIVER"))allow(a,"DELIVERY","CASHIER");else allow(a);
  return orders.change(id,req,a.getName(),owner(a));
 }
 @PostMapping("/orders/{id}/exclusions") Object edit(@PathVariable UUID id,@Valid @RequestBody Orders.Edit req,Authentication a){allow(a,"CASHIER");return orders.edit(id,req,a.getName());}
 @PostMapping("/orders/{id}/payments") Object pay(@PathVariable UUID id,@Valid @RequestBody Orders.Payment req,Authentication a){allow(a,"CASHIER");return orders.pay(id,req,a.getName());}
 public record NewUser(@Pattern(regexp="[a-zA-Z0-9._-]{3,60}") @NotNull String username,@Size(min=12,max=72) @NotNull String password,@Pattern(regexp="OWNER|CASHIER|KITCHEN|DELIVERY") @NotNull String role){}
 @PostMapping("/users") @Transactional Object user(@Valid @RequestBody NewUser u,Authentication a){allow(a);db.update("insert into app_user(username,password,role) values(?,?,?)",u.username(),encoder.encode(u.password()),u.role());orders.audit(null,"USER_CREATED",a.getName(),u.username()+" "+u.role());return Map.of("username",u.username());}
 @GetMapping("/users") Object users(Authentication a){allow(a);return db.queryForList("select username,role,enabled from app_user order by username");}
 public record AccountChange(@NotNull Boolean enabled,@Size(min=12,max=72) String password){}
 @PostMapping("/users/{username}") @Transactional Object account(@PathVariable String username,@Valid @RequestBody AccountChange r,Authentication a){allow(a);db.queryForObject("select id from shop where id=1 for update",Integer.class);var rows=db.queryForList("select * from app_user where username=?",username);if(rows.isEmpty())throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Usuário não encontrado");var u=rows.getFirst();if(!r.enabled()&&u.get("role").equals("OWNER")&&Boolean.TRUE.equals(u.get("enabled")))Orders.require(db.queryForObject("select count(*) from app_user where role='OWNER' and enabled=true",Integer.class)>1,"Não desative o último proprietário");db.update("update app_user set enabled=?,security_stamp=security_stamp+1 where username=?",r.enabled(),username);if(r.password()!=null)db.update("update app_user set password=? where username=?",encoder.encode(r.password()),username);orders.audit(null,"USER_ACCESS_CHANGED",a.getName(),username+" enabled="+r.enabled());return Map.of("username",username,"sessions","Sessões anteriores revogadas no próximo acesso");}
 @GetMapping("/report") Object report(@RequestParam LocalDate date,Authentication a){allow(a);return Map.of("date",date,"timezone","UTC","scope","Recebimentos declarados deste sistema; nÃ£o Ã© conciliaÃ§Ã£o bancÃ¡ria ou fechamento de turno", "methods",db.queryForList("select method,sum(amount) as total from receipt where created_at>=? and created_at<? group by method",date.atStartOfDay().atOffset(java.time.ZoneOffset.UTC),date.plusDays(1).atStartOfDay().atOffset(java.time.ZoneOffset.UTC)));}
 @GetMapping("/export") Object export(Authentication a){allow(a);return Map.of("orders",orders.list(),"scope","AtÃ© 200 pedidos mais recentes; exportaÃ§Ã£o operacional, nÃ£o backup", "events",db.queryForList("select * from audit_event order by created_at desc limit 1000"));}
 public record Cost(@NotBlank @Size(max=120) String preparation,@DecimalMin("0.00") @Digits(integer=8,fraction=2) BigDecimal batchCost,@Min(1) @Max(10000000) int yieldGrams,@Min(1) @Max(50000) int portionGrams,@DecimalMin("0.00") @Digits(integer=6,fraction=2) BigDecimal packaging){}
 @PostMapping("/costs") @Transactional Object cost(@Valid @RequestBody Cost s,Authentication a){allow(a);UUID id=UUID.randomUUID();db.update("insert into cost_sample(id,preparation,batch_cost,yield_grams,portion_grams,packaging,author) values(?,?,?,?,?,?,?)",id,s.preparation(),s.batchCost(),s.yieldGrams(),s.portionGrams(),s.packaging(),a.getName());orders.audit(null,"COST_RECORDED",a.getName(),id.toString());boolean complete=s.batchCost()!=null&&s.packaging()!=null;var result=new LinkedHashMap<String,Object>();result.put("id",id);result.put("complete",complete);result.put("estimatedCost",complete?s.batchCost().multiply(BigDecimal.valueOf(s.portionGrams())).divide(BigDecimal.valueOf(s.yieldGrams()),6,RoundingMode.HALF_UP).add(s.packaging()).setScale(2,RoundingMode.HALF_UP):null);result.put("scope","Estimativa de uma preparaÃ§Ã£o homogÃªnea e embalagem; nÃ£o Ã© CMV nem lucro lÃ­quido");return result;}
}
