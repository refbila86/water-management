package mz.co.water.controller.bean;
import mz.co.water.entity.*; import mz.co.water.entity.enums.*; import mz.co.water.service.*;
import org.springframework.stereotype.Component; import org.springframework.context.annotation.Scope;
import jakarta.annotation.PostConstruct; import jakarta.faces.application.FacesMessage; import jakarta.faces.context.FacesContext;
import java.util.*; import java.math.BigDecimal; import java.time.LocalDate;
@Component @Scope("session") public class TariffBean{
 private final ITariffService service; 
 private List<TariffEntity> list=new ArrayList<>(); private TariffEntity entity=new TariffEntity();
 public TariffBean(ITariffService service){this.service=service;}
 @PostConstruct public void init(){load();}
 public void load(){list=service.findAll();}
 public String create(){entity=new TariffEntity(); return "tariffs-include?faces-redirect=true";}
 public String edit(TariffEntity e){entity=e; return "tariffs-include?faces-redirect=true";}
 public String save(){try{service.save(entity);load();FacesContext.getCurrentInstance().addMessage(null,new FacesMessage("Guardado com sucesso"));return "tariffs?faces-redirect=true";}catch(Exception ex){FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,ex.getMessage(),null));return null;}}
 public void delete(TariffEntity e){service.delete(e.getId());load();}
 public List<TariffEntity> getList(){return list;} public TariffEntity getEntity(){return entity;} public void setEntity(TariffEntity e){entity=e;}

}
