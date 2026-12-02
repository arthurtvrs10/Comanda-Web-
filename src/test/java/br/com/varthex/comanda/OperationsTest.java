package br.com.varthex.comanda;
import java.util.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import static org.assertj.core.api.Assertions.*;
@SpringBootTest(properties={"spring.datasource.url=jdbc:h2:mem:operations;MODE=PostgreSQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1","comanda.admin.password=test-only-password-123"})
class OperationsTest {
 @Autowired Operations service;@Autowired Orders orders;@Autowired JdbcTemplate db;
 final UsernamePasswordAuthenticationToken owner=new UsernamePasswordAuthenticationToken("owner","",List.of(new SimpleGrantedAuthority("ROLE_OWNER")));
 @BeforeEach void clean(){for(String table:List.of("audit_event","receipt","order_item","sale_order","cash_movement","cash_shift","purchase","production_batch","catalog"))db.update("delete from "+table);}
 @Test void onlyOneShiftAndReplay(){UUID id=UUID.randomUUID();service.open(new Operations.Open(id,new BigDecimal("50")),owner);service.open(new Operations.Open(id,new BigDecimal("50")),owner);assertThatThrownBy(()->service.open(new Operations.Open(UUID.randomUUID(),BigDecimal.ZERO),owner)).hasMessageContaining("aberto");}
 @Test void cashExpectedIncludesMovesAndNetCashNotTendered(){UUID shift=UUID.randomUUID();service.open(new Operations.Open(shift,new BigDecimal("50")),owner);service.movement(new Operations.Movement(UUID.randomUUID(),shift,"IN",new BigDecimal("10"),"Troco"),owner);service.movement(new Operations.Movement(UUID.randomUUID(),shift,"OUT",new BigDecimal("5"),"Retirada"),owner);UUID product=UUID.randomUUID();db.update("insert into catalog(id,name,mode,price,ingredients) values(?,'Bebida','DRINK',5,'')",product);UUID id=UUID.randomUUID();orders.create(new Orders.Create(id,"x",List.of(new Orders.Line(product,1,0,List.of()))),"a");orders.pay(id,new Orders.Payment(UUID.randomUUID(),"CASH",new BigDecimal("5"),new BigDecimal("20")),"a");service.close(shift,new Operations.Close(new BigDecimal("60")),owner);assertThat(db.queryForObject("select expected from cash_shift where id=?",BigDecimal.class,shift)).isEqualTo(new BigDecimal("60.00"));assertThatThrownBy(()->service.movement(new Operations.Movement(UUID.randomUUID(),shift,"IN",BigDecimal.ONE,"x"),owner)).hasMessageContaining("não está aberto");}
 @Test void purchaseReplayDoesNotDoubleCosts(){var r=new Operations.Purchase(UUID.randomUUID(),"Arroz",new BigDecimal("5"),"KG",new BigDecimal("30"),LocalDate.of(2026,12,1));service.purchase(r,owner);service.purchase(r,owner);assertThat(db.queryForObject("select count(*) from purchase",Integer.class)).isEqualTo(1);}
 @Test void productionDoesNotDoubleCountWaste(){UUID id=UUID.randomUUID();var batch=new Operations.Batch(id,"Arroz",1000);service.batch(batch,owner);service.batch(batch,owner);assertThatThrownBy(()->service.closeBatch(id,new Operations.BatchClose(900,200),owner)).hasMessageContaining("excedem");service.closeBatch(id,new Operations.BatchClose(100,50),owner);service.closeBatch(id,new Operations.BatchClose(100,50),owner);assertThatThrownBy(()->service.closeBatch(id,new Operations.BatchClose(200,50),owner)).hasMessageContaining("já fechado");}
 @Test void cashierCannotOpenShift(){var cashier=new UsernamePasswordAuthenticationToken("cashier","",List.of(new SimpleGrantedAuthority("ROLE_CASHIER")));assertThatThrownBy(()->service.open(new Operations.Open(UUID.randomUUID(),BigDecimal.ZERO),cashier)).hasMessageContaining("proprietário");}
}
