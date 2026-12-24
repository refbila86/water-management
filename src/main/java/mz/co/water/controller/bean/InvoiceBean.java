package mz.co.water.controller.bean;
import mz.co.water.entity.*; import mz.co.water.entity.enums.*; import mz.co.water.service.*;
import org.springframework.stereotype.Component; import org.springframework.context.annotation.Scope;
import jakarta.annotation.PostConstruct; import jakarta.faces.application.FacesMessage; import jakarta.faces.context.FacesContext;
import java.math.BigDecimal; import java.time.LocalDate; import java.util.*;
@Component @Scope("session") public class InvoiceBean{
 private final IInvoiceService invoiceService; private final IWaterConnectionService connectionService; private final LoggedUserBean loggedUserBean;
 private List<InvoiceEntity> list=new ArrayList<>(); private InvoiceEntity entity;
 private Long connectionId; private Integer month=LocalDate.now().getMonthValue(); private Integer year=LocalDate.now().getYear();
 private BigDecimal currentReading=BigDecimal.ZERO, invoicesAmount=BigDecimal.ZERO, contractAmount=BigDecimal.ZERO,
  infractionAmount=BigDecimal.ZERO, materialAmount=BigDecimal.ZERO, extraAmount=BigDecimal.ZERO, installmentAmount=BigDecimal.ZERO;
 private String observations; private boolean meterChanged; private String cancelReason;
 public InvoiceBean(IInvoiceService i,IWaterConnectionService c,LoggedUserBean l){invoiceService=i;connectionService=c;loggedUserBean=l;}
 @PostConstruct public void init(){load();}
 public void load(){list=invoiceService.findAll();}
 public String create(){return "invoice-include?faces-redirect=true";}
 public String issue(){try{Map<InvoiceItemTypeEnum,BigDecimal> charges=new EnumMap<>(InvoiceItemTypeEnum.class);
   charges.put(InvoiceItemTypeEnum.EXTRA,invoicesAmount); charges.put(InvoiceItemTypeEnum.CONTRACT,contractAmount);
   charges.put(InvoiceItemTypeEnum.INFRACTION,infractionAmount); charges.put(InvoiceItemTypeEnum.MATERIAL,materialAmount);
   charges.put(InvoiceItemTypeEnum.INSTALLMENT,installmentAmount);
   // extraAmount soma ao EXTRA
   charges.put(InvoiceItemTypeEnum.EXTRA,nz(invoicesAmount).add(nz(extraAmount)));
   entity=invoiceService.issue(connectionService.findById(connectionId),month,year,currentReading,charges,observations,loggedUserBean.getUser(),meterChanged);
   entity=invoiceService.findById(entity.getId());
   load(); return "invoice-print?faces-redirect=true";
  }catch(Exception ex){FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,ex.getMessage(),null));return null;}}
 private BigDecimal nz(BigDecimal v){return v==null?BigDecimal.ZERO:v;}
 public String print(InvoiceEntity e){entity=invoiceService.findById(e.getId());return "invoice-print?faces-redirect=true";}
 public void cancel(InvoiceEntity e){try{invoiceService.cancel(e.getId(),cancelReason);load();}
   catch(Exception ex){FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,ex.getMessage(),null));}}
 public void applyLateFees(){int n=invoiceService.applyLateFees();load();
  FacesContext.getCurrentInstance().addMessage(null,new FacesMessage("Multas aplicadas: "+n));}
 public boolean isMeterChanged(){return meterChanged;} public void setMeterChanged(boolean m){meterChanged=m;}
 public String getCancelReason(){return cancelReason;} public void setCancelReason(String c){cancelReason=c;}
 public List<WaterConnectionEntity> getConnections(){return connectionService.findAll();}
 public List<InvoiceEntity> getList(){return list;} public InvoiceEntity getEntity(){return entity;} public void setEntity(InvoiceEntity e){entity=e;}
 public Long getConnectionId(){return connectionId;} public void setConnectionId(Long c){connectionId=c;}
 public Integer getMonth(){return month;} public void setMonth(Integer m){month=m;}
 public Integer getYear(){return year;} public void setYear(Integer y){year=y;}
 public BigDecimal getCurrentReading(){return currentReading;} public void setCurrentReading(BigDecimal v){currentReading=v;}
 public BigDecimal getInvoicesAmount(){return invoicesAmount;} public void setInvoicesAmount(BigDecimal v){invoicesAmount=v;}
 public BigDecimal getContractAmount(){return contractAmount;} public void setContractAmount(BigDecimal v){contractAmount=v;}
 public BigDecimal getInfractionAmount(){return infractionAmount;} public void setInfractionAmount(BigDecimal v){infractionAmount=v;}
 public BigDecimal getMaterialAmount(){return materialAmount;} public void setMaterialAmount(BigDecimal v){materialAmount=v;}
 public BigDecimal getExtraAmount(){return extraAmount;} public void setExtraAmount(BigDecimal v){extraAmount=v;}
 public BigDecimal getInstallmentAmount(){return installmentAmount;} public void setInstallmentAmount(BigDecimal v){installmentAmount=v;}
 public String getObservations(){return observations;} public void setObservations(String o){observations=o;}
}
