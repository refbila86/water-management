package mz.co.water.controller.bean;
import mz.co.water.entity.*; import mz.co.water.entity.enums.*; import mz.co.water.service.*;
import org.springframework.stereotype.Component; import org.springframework.context.annotation.Scope;
import jakarta.annotation.PostConstruct; import jakarta.faces.application.FacesMessage; import jakarta.faces.context.FacesContext;
import java.io.Serializable; import java.time.Year; import java.util.*;
@Component @Scope("session") public class ZoneBean implements Serializable {
 private static final long serialVersionUID = 1L;
 private final IZoneService service; 
 private List<ZoneEntity> list=new ArrayList<>(); private ZoneEntity entity=new ZoneEntity();
 public ZoneBean(IZoneService service){this.service=service;}
 @PostConstruct public void init(){load();}
 public void load(){list=service.findAll();}
 public String create(){entity=new ZoneEntity(); entity.setCode(generateZoneCode()); entity.setActive(true); return "zones-include?faces-redirect=true";}
 public String edit(ZoneEntity e){entity=e; return "zones-include?faces-redirect=true";}
 public String save(){
  try{
   if(entity.getCode()==null || entity.getCode().isBlank()){ entity.setCode(generateZoneCode()); }
   service.save(entity);load();
   FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_INFO,"Sucesso","Zona guardada com sucesso!"));
   return "zones?faces-redirect=true";
  }catch(Exception ex){
   FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,ex.getMessage(),null));
   return null;
  }
 }
 public void delete(ZoneEntity e){service.delete(e.getId());load();}
 private String generateZoneCode(){
  String prefix="ZONA-"+Year.now().getValue()+"-";
  long totalThisYear=list.stream().filter(c->c.getCode()!=null && c.getCode().startsWith(prefix)).count();
  return prefix + String.format("%04d", totalThisYear + 1);
 }
 public List<ZoneEntity> getList(){return list;}
 public ZoneEntity getEntity(){
  if(entity!=null && entity.getId()==null && (entity.getCode()==null || entity.getCode().isBlank())){
   entity.setCode(generateZoneCode());
  }
  return entity;
 }
 public void setEntity(ZoneEntity e){entity=e;}

}
