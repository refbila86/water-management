package mz.co.water.controller.bean;
import mz.co.water.entity.*; import mz.co.water.entity.enums.*; import mz.co.water.service.*;
import org.springframework.stereotype.Component; import org.springframework.context.annotation.Scope;
import jakarta.annotation.PostConstruct; import jakarta.faces.application.FacesMessage; import jakarta.faces.context.FacesContext;
import java.math.BigDecimal; import java.util.*;
@Component @Scope("session") public class PaymentBean{
 private final IPaymentService paymentService; private final IWaterConnectionService connectionService; private final IInvoiceService invoiceService; private final LoggedUserBean loggedUserBean;
 private List<PaymentEntity> list=new ArrayList<>(); private Long connectionId; private BigDecimal amount=BigDecimal.ZERO;
 private PaymentMethodEnum method=PaymentMethodEnum.CASH; private String reference;
 private String selectedContractNumber; private List<InvoiceEntity> unpaidInvoices=new ArrayList<>();
 public PaymentBean(IPaymentService p,IWaterConnectionService c,IInvoiceService i,LoggedUserBean l){paymentService=p;connectionService=c;invoiceService=i;loggedUserBean=l;}
 @PostConstruct public void init(){load();}
 public void load(){list=paymentService.findAll();}
 public String create(){connectionId=null; amount=BigDecimal.ZERO; method=PaymentMethodEnum.CASH; reference=null; selectedContractNumber=null; unpaidInvoices=new ArrayList<>(); return "payment-include?faces-redirect=true";}
 public void onConnectionChange(){
  selectedContractNumber=null; unpaidInvoices=new ArrayList<>();
  if(connectionId!=null){
   WaterConnectionEntity c=connectionService.findById(connectionId);
   if(c!=null){ selectedContractNumber=c.getContractNumber(); }
   unpaidInvoices=invoiceService.findUnpaidByConnection(connectionId);
  }
 }
 public String receive(){try{paymentService.receive(connectionService.findById(connectionId),amount,method,reference,loggedUserBean.getUser());
   load();FacesContext.getCurrentInstance().addMessage(null,new FacesMessage("Pagamento registado"));return "payments?faces-redirect=true";
  }catch(Exception ex){FacesContext.getCurrentInstance().addMessage(null,new FacesMessage(FacesMessage.SEVERITY_ERROR,ex.getMessage(),null));return null;}}
 public List<WaterConnectionEntity> getConnections(){return connectionService.findAll();}
 public PaymentMethodEnum[] getMethods(){return PaymentMethodEnum.values();}
 public List<PaymentEntity> getList(){return list;}
 public Long getConnectionId(){return connectionId;} public void setConnectionId(Long c){connectionId=c;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal a){amount=a;}
 public PaymentMethodEnum getMethod(){return method;} public void setMethod(PaymentMethodEnum m){method=m;}
 public String getReference(){return reference;} public void setReference(String r){reference=r;}
 public String getSelectedContractNumber(){return selectedContractNumber;} public void setSelectedContractNumber(String s){selectedContractNumber=s;}
 public List<InvoiceEntity> getUnpaidInvoices(){return unpaidInvoices;} public void setUnpaidInvoices(List<InvoiceEntity> u){unpaidInvoices=u;}
}
