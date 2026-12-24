package mz.co.water.controller.bean;
import mz.co.water.entity.UserAccountEntity; import mz.co.water.service.IUserAccountService;
import org.springframework.stereotype.Component; import org.springframework.context.annotation.Scope;
import org.springframework.security.core.context.SecurityContextHolder;
@Component @Scope("session") public class LoggedUserBean{
 private final IUserAccountService service; public LoggedUserBean(IUserAccountService s){service=s;}
 public UserAccountEntity getUser(){String u=SecurityContextHolder.getContext().getAuthentication().getName();return service.findByUsername(u);}
 public String getName(){UserAccountEntity u=getUser();return u==null?"":u.getName();}
 public String getRole(){UserAccountEntity u=getUser();return u==null?"":u.getRole().name();}
 public boolean isAdmin(){return "ADMIN".equals(getRole());}
}
