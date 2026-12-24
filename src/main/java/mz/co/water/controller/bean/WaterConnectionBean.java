package mz.co.water.controller.bean;
import mz.co.water.entity.*; import mz.co.water.entity.enums.*; import mz.co.water.service.*;
import org.springframework.stereotype.Component; import org.springframework.context.annotation.Scope;
import jakarta.annotation.PostConstruct; import jakarta.faces.application.FacesMessage; import jakarta.faces.context.FacesContext;
import java.io.Serializable; import java.time.Year; import java.util.*;
@Component @Scope("session") public class WaterConnectionBean implements Serializable {
 private static final long serialVersionUID = 1L;
 private final IWaterConnectionService service; private final ICustomerService customerService; private final IZoneService zoneService; private Long customerId; private Long zoneId;
 private List<WaterConnectionEntity> list=new ArrayList<>(); private WaterConnectionEntity entity=new WaterConnectionEntity();
 public WaterConnectionBean(IWaterConnectionService service,ICustomerService customerService,IZoneService zoneService){this.service=service;this.customerService=customerService;this.zoneService=zoneService;}
 @PostConstruct public void init(){load();}
 public void load(){list=service.findAll();}
 public String create(){
  entity=new WaterConnectionEntity();
  entity.setConnectionNumber(generateConnectionNumber());
  entity.setStatus(ConnectionStatusEnum.ACTIVE);
  customerId=null; zoneId=null;
  return "connections-include?faces-redirect=true";
 }
 public String edit(WaterConnectionEntity e){
  entity=e;
  customerId=(e!=null && e.getCustomer()!=null)?e.getCustomer().getId():null;
  zoneId=(e!=null && e.getZone()!=null)?e.getZone().getId():null;
  return "connections-include?faces-redirect=true";
 }
 public String save(){
  try{
   if(entity.getConnectionNumber()==null || entity.getConnectionNumber().isBlank()){
    entity.setConnectionNumber(generateConnectionNumber());
   }
   if(customerId!=null) entity.setCustomer(customerService.findById(customerId)); else entity.setCustomer(null);
   if(zoneId!=null) entity.setZone(zoneService.findById(zoneId)); else entity.setZone(null);
   service.save(entity);load();
   FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_INFO,"Sucesso","Ligação guardada com sucesso!"));
   return "connections?faces-redirect=true";
  }catch(Exception ex){
   FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,ex.getMessage(),null));
   return null;
  }
 }
 public void delete(WaterConnectionEntity e){service.delete(e.getId());load();}
 private String generateConnectionNumber(){
  String prefix="CON-"+Year.now().getValue()+"-";
  long totalThisYear=list.stream().filter(c->c.getConnectionNumber()!=null && c.getConnectionNumber().startsWith(prefix)).count();
  return prefix + String.format("%04d", totalThisYear + 1);
 }
 public List<WaterConnectionEntity> getList(){return list;} public WaterConnectionEntity getEntity(){
  if(entity!=null && entity.getId()==null && (entity.getConnectionNumber()==null || entity.getConnectionNumber().isBlank())){
   // garante geração automática ao abrir/visualizar formulário de nova ligação
   entity.setConnectionNumber(generateConnectionNumber());
  }
  return entity;
 }
 public void setEntity(WaterConnectionEntity e){entity=e;}

 public List<CustomerEntity> getCustomers(){return customerService.findAll();}
 public List<ZoneEntity> getZones(){return zoneService.findAll();}
 public ConnectionStatusEnum[] getStatuses(){return ConnectionStatusEnum.values();}
 public Long getCustomerId(){return customerId;} public void setCustomerId(Long c){customerId=c;}
 public Long getZoneId(){return zoneId;} public void setZoneId(Long z){zoneId=z;}

}
