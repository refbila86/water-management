package mz.co.water.controller.bean;
import mz.co.water.entity.*; import mz.co.water.entity.enums.*; import mz.co.water.service.*;
import org.springframework.stereotype.Component; import org.springframework.context.annotation.Scope;
import jakarta.annotation.PostConstruct; import jakarta.faces.application.FacesMessage; import jakarta.faces.context.FacesContext;
import java.util.*; import java.math.BigDecimal; import java.time.LocalDate;
@Component @Scope("session") public class MeterBean{
 private final IMeterService service; private final IWaterConnectionService connectionService; private Long connectionId;
 private List<MeterEntity> list=new ArrayList<>(); private MeterEntity entity=new MeterEntity();
 public MeterBean(IMeterService service,IWaterConnectionService connectionService){this.service=service;this.connectionService=connectionService;}
 @PostConstruct public void init(){load();}
 public void load(){list=service.findAll();}
 public String create(){entity=new MeterEntity(); return "meters-include?faces-redirect=true";}
 public String edit(MeterEntity e){entity=e; return "meters-include?faces-redirect=true";}
 public String save(){try{if(connectionId!=null)entity.setConnection(connectionService.findById(connectionId)); service.save(entity);load();FacesContext.getCurrentInstance().addMessage(null,new FacesMessage("Guardado com sucesso"));return "meters?faces-redirect=true";}catch(Exception ex){FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,ex.getMessage(),null));return null;}}
 public void delete(MeterEntity e){service.delete(e.getId());load();}
 public List<MeterEntity> getList(){return list;} public MeterEntity getEntity(){return entity;} public void setEntity(MeterEntity e){entity=e;}
 public List<WaterConnectionEntity> getConnections(){return connectionService.findAll();} public Long getConnectionId(){return connectionId;} public void setConnectionId(Long c){connectionId=c;}
}
