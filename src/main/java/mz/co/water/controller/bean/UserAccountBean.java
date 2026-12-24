package mz.co.water.controller.bean;
import mz.co.water.entity.*; import mz.co.water.entity.enums.*; import mz.co.water.service.*;
import org.springframework.stereotype.Component; import org.springframework.context.annotation.Scope;
import jakarta.annotation.PostConstruct; import jakarta.faces.application.FacesMessage; import jakarta.faces.context.FacesContext;
import java.util.*; import java.math.BigDecimal; import java.time.LocalDate;
@Component @Scope("session") public class UserAccountBean{
 private final IUserAccountService service; 
 private List<UserAccountEntity> list=new ArrayList<>(); private UserAccountEntity entity=new UserAccountEntity();
 public UserAccountBean(IUserAccountService service){this.service=service;}
 @PostConstruct public void init(){load();}
 public void load(){list=service.findAll();}
 public String create(){entity=new UserAccountEntity(); return "users-include?faces-redirect=true";}
 public String edit(UserAccountEntity e){entity=e; return "users-include?faces-redirect=true";}
 public String save(){try{service.save(entity);load();FacesContext.getCurrentInstance().addMessage(null,new FacesMessage("Guardado com sucesso"));return "users?faces-redirect=true";}catch(Exception ex){FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,ex.getMessage(),null));return null;}}
 public void delete(UserAccountEntity e){service.delete(e.getId());load();}
 public List<UserAccountEntity> getList(){return list;} public UserAccountEntity getEntity(){return entity;} public void setEntity(UserAccountEntity e){entity=e;}
 public RoleEnum[] getRoles(){return RoleEnum.values();}
}
