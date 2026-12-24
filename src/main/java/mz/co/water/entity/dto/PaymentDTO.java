package mz.co.water.entity.dto;
import java.math.BigDecimal; import java.time.*;
public class PaymentDTO {
 private Long id;
 private String customerName;
 private String connectionNumber;
 private LocalDate paymentDate;
 private BigDecimal amount;
 private String method;
 private String reference;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getCustomerName(){return customerName;} public void setCustomerName(String customerName){this.customerName=customerName;}
 public String getConnectionNumber(){return connectionNumber;} public void setConnectionNumber(String connectionNumber){this.connectionNumber=connectionNumber;}
 public LocalDate getPaymentDate(){return paymentDate;} public void setPaymentDate(LocalDate paymentDate){this.paymentDate=paymentDate;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal amount){this.amount=amount;}
 public String getMethod(){return method;} public void setMethod(String method){this.method=method;}
 public String getReference(){return reference;} public void setReference(String reference){this.reference=reference;}
}
