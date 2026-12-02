package br.com.varthex.comanda;
import org.springframework.context.annotation.*;
import org.springframework.boot.ApplicationRunner;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
@Configuration
public class SecurityConfig {
 @Bean PasswordEncoder encoder(){return new BCryptPasswordEncoder();}
 @Bean UserDetailsService users(JdbcTemplate db){return username -> {
  var rows=db.queryForList("select * from app_user where username=? and enabled=true",username);
  if(rows.isEmpty()) throw new UsernameNotFoundException("Acesso inválido");
  var u=rows.getFirst(); return User.withUsername(username).password((String)u.get("password")).roles((String)u.get("role")).build();
 };}
 @Bean SecurityFilterChain security(HttpSecurity http,JdbcTemplate db) throws Exception {
  var guard=new SessionGuard(db);
  return http.authorizeHttpRequests(a->a.requestMatchers("/","/index.html","/style.css","/brand.svg","/privacidade.html","/termos.html").permitAll().anyRequest().authenticated())
   .addFilterBefore(guard,org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter.class)
   .formLogin(f->f.successHandler((req,res,auth)->{guard.succeeded(req);int stamp=db.queryForObject("select security_stamp from app_user where username=?",Integer.class,auth.getName());req.getSession().setAttribute("comanda.securityStamp",stamp);res.sendRedirect("/app.html");}).failureHandler((req,res,ex)->{guard.failed(req);res.sendRedirect("/login?error");}))
   .exceptionHandling(e->e.defaultAuthenticationEntryPointFor((req,res,ex)->res.sendError(401),req->req.getRequestURI().startsWith("/api/")))
   .headers(h->h.contentSecurityPolicy(p->p.policyDirectives("default-src 'self'; style-src 'self'; script-src 'self'; img-src 'self'; frame-ancestors 'none'; form-action 'self'; base-uri 'self'")))
   .build();
 }
 @Bean ApplicationRunner bootstrap(JdbcTemplate db,PasswordEncoder encoder,@Value("${comanda.admin.password}") String password,@Value("${comanda.admin.username}") String username,@Value("${comanda.reset-admin:false}") boolean reset){return args->{
  if(db.queryForObject("select count(*) from app_user",Integer.class)==0){
   if(password.length()<12) throw new IllegalStateException("Defina COMANDA_ADMIN_PASSWORD com pelo menos 12 caracteres antes do primeiro início.");
   db.update("insert into app_user(username,password,role) values(?,?,'OWNER')",username,encoder.encode(password));
  }else if(reset){
   if(password.length()<12||password.length()>72)throw new IllegalStateException("Recuperação exige senha de 12 a 72 caracteres.");
   int changed=db.update("update app_user set password=?,enabled=true,security_stamp=security_stamp+1 where username=? and role='OWNER'",encoder.encode(password),username);
   if(changed!=1)throw new IllegalStateException("Proprietário informado não encontrado.");
   db.update("insert into audit_event(id,action,author,detail) values(?,'OWNER_RECOVERY','LOCAL_OPERATOR',?)",java.util.UUID.randomUUID(),username);
  }
 };}
}
