package mz.co.water.controller.bean;
import mz.co.water.entity.*; import mz.co.water.entity.enums.*; import mz.co.water.service.*;
import org.springframework.stereotype.Component; import org.springframework.context.annotation.Scope;
import jakarta.annotation.PostConstruct; import jakarta.faces.application.FacesMessage; import jakarta.faces.context.FacesContext;
import java.util.*; import java.math.BigDecimal; import java.time.LocalDate;
@Component @Scope("session") public class CompanySettingsBean{
 private final ICompanySettingsService service; 
 private List<CompanySettingsEntity> list=new ArrayList<>(); private CompanySettingsEntity entity=new CompanySettingsEntity();
 public CompanySettingsBean(ICompanySettingsService service){this.service=service;}
 @PostConstruct public void init(){load();}
 public void load(){list=service.findAll();}
 public String create(){entity=new CompanySettingsEntity(); return "settings-include?faces-redirect=true";}
 public String edit(CompanySettingsEntity e){entity=e; return "settings-include?faces-redirect=true";}
 public String save(){try{service.save(entity);load();FacesContext.getCurrentInstance().addMessage(null,new FacesMessage("Guardado com sucesso"));return "settings?faces-redirect=true";}catch(Exception ex){FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,ex.getMessage(),null));return null;}}
 public void delete(CompanySettingsEntity e){service.delete(e.getId());load();}
 public List<CompanySettingsEntity> getList(){return list;} public CompanySettingsEntity getEntity(){return entity;} public void setEntity(CompanySettingsEntity e){entity=e;}

}
