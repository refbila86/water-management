package mz.co.water.entity.dto;
import java.math.BigDecimal; import java.time.*;
public class CustomerDTO {
 private Long id;
 private String customerNumber;
 private String name;
 private String phone;
 private String address;
 private Boolean active;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getCustomerNumber(){return customerNumber;} public void setCustomerNumber(String customerNumber){this.customerNumber=customerNumber;}
 public String getName(){return name;} public void setName(String name){this.name=name;}
 public String getPhone(){return phone;} public void setPhone(String phone){this.phone=phone;}
 public String getAddress(){return address;} public void setAddress(String address){this.address=address;}
 public Boolean getActive(){return active;} public void setActive(Boolean active){this.active=active;}
}
