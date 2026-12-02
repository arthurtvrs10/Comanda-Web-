package br.com.varthex.comanda;
import java.io.IOException;
import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.web.filter.OncePerRequestFilter;
/** Local access protection; counters deliberately reset on application restart. */
public class SessionGuard extends OncePerRequestFilter {
 private final JdbcTemplate db;
 private record Attempt(int failures,long until){}
 private final ConcurrentHashMap<String,Attempt> attempts=new ConcurrentHashMap<>();
 public SessionGuard(JdbcTemplate db){this.db=db;}
 private String key(HttpServletRequest r){return r.getRemoteAddr();}
 public void failed(HttpServletRequest r){long now=Instant.now().getEpochSecond();attempts.entrySet().removeIf(e->e.getValue().until<now);attempts.compute(key(r),(k,v)->new Attempt(v==null||v.until<now?1:v.failures+1,now+300));}
 public void succeeded(HttpServletRequest r){attempts.remove(key(r));}
 @Override protected void doFilterInternal(HttpServletRequest r,HttpServletResponse response,FilterChain chain)throws IOException,ServletException{
  if(r.getMethod().equals("POST")&&r.getRequestURI().equals(r.getContextPath()+"/login")){var a=attempts.get(key(r));if(a!=null&&a.failures>=10&&a.until>Instant.now().getEpochSecond()){response.sendError(429,"Muitas tentativas. Aguarde cinco minutos.");return;}}
  var auth=SecurityContextHolder.getContext().getAuthentication();
  if(auth!=null&&auth.isAuthenticated()&&!(auth instanceof AnonymousAuthenticationToken)){
   var rows=db.queryForList("select enabled,security_stamp from app_user where username=?",auth.getName());
   if(!rows.isEmpty()){
    var user=rows.getFirst();int stamp=((Number)user.get("security_stamp")).intValue();var session=r.getSession();Object old=session.getAttribute("comanda.securityStamp");
    if(Boolean.FALSE.equals(user.get("enabled"))||(old!=null&&!old.equals(stamp))){session.invalidate();SecurityContextHolder.clearContext();response.sendError(401,"Acesso revogado. Entre novamente.");return;}
    session.setAttribute("comanda.securityStamp",stamp);
   }
  }
  chain.doFilter(r,response);
 }
}
