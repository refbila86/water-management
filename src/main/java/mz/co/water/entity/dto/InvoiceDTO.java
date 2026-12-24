package mz.co.water.entity.dto;
import java.math.BigDecimal; import java.time.*;
public class InvoiceDTO {
 private Long id;
 private Long invoiceNumber;
 private String customerName;
 private String connectionNumber;
 private Integer month;
 private Integer year;
 private BigDecimal consumption;
 private BigDecimal totalAmount;
 private BigDecimal paidAmount;
 private BigDecimal balance;
 private String status;
 private LocalDate dueDate;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public Long getInvoiceNumber(){return invoiceNumber;} public void setInvoiceNumber(Long invoiceNumber){this.invoiceNumber=invoiceNumber;}
 public String getCustomerName(){return customerName;} public void setCustomerName(String customerName){this.customerName=customerName;}
 public String getConnectionNumber(){return connectionNumber;} public void setConnectionNumber(String connectionNumber){this.connectionNumber=connectionNumber;}
 public Integer getMonth(){return month;} public void setMonth(Integer month){this.month=month;}
 public Integer getYear(){return year;} public void setYear(Integer year){this.year=year;}
 public BigDecimal getConsumption(){return consumption;} public void setConsumption(BigDecimal consumption){this.consumption=consumption;}
 public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal totalAmount){this.totalAmount=totalAmount;}
 public BigDecimal getPaidAmount(){return paidAmount;} public void setPaidAmount(BigDecimal paidAmount){this.paidAmount=paidAmount;}
 public BigDecimal getBalance(){return balance;} public void setBalance(BigDecimal balance){this.balance=balance;}
 public String getStatus(){return status;} public void setStatus(String status){this.status=status;}
 public LocalDate getDueDate(){return dueDate;} public void setDueDate(LocalDate dueDate){this.dueDate=dueDate;}
}
