package mz.co.water.entity.dto;
import java.math.BigDecimal; import java.time.*;
public class WaterConnectionDTO {
 private Long id;
 private String connectionNumber;
 private Long customerId;
 private String customerName;
 private String zoneName;
 private String status;
 private BigDecimal balance;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getConnectionNumber(){return connectionNumber;} public void setConnectionNumber(String connectionNumber){this.connectionNumber=connectionNumber;}
 public Long getCustomerId(){return customerId;} public void setCustomerId(Long customerId){this.customerId=customerId;}
 public String getCustomerName(){return customerName;} public void setCustomerName(String customerName){this.customerName=customerName;}
 public String getZoneName(){return zoneName;} public void setZoneName(String zoneName){this.zoneName=zoneName;}
 public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
 public BigDecimal getBalance(){return balance;} public void setBalance(BigDecimal balance){this.balance=balance;}
}
