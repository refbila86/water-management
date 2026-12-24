package mz.co.water.entity;
import jakarta.persistence.*; import java.io.Serializable; import java.math.BigDecimal; import java.time.*; import mz.co.water.entity.enums.*; import java.util.*;
@Entity @Table(name="company_settings")
@NamedQueries({@NamedQuery(name="CompanySettingsEntity.findAll",query="SELECT c FROM CompanySettingsEntity c")})
public class CompanySettingsEntity implements Serializable{
 private static final long serialVersionUID=1L;
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="name") private String name;
 @Column(name="address") private String address;
 @Column(name="nuit") private String nuit;
 @Column(name="phone") private String phone;
 @Column(name="late_fee_percentage") private BigDecimal lateFeePercentage;
 @Column(name="due_days") private Integer dueDays;

 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getName(){return name;} public void setName(String name){this.name=name;}
 public String getAddress(){return address;} public void setAddress(String address){this.address=address;}
 public String getNuit(){return nuit;} public void setNuit(String nuit){this.nuit=nuit;}
 public String getPhone(){return phone;} public void setPhone(String phone){this.phone=phone;}
 public BigDecimal getLateFeePercentage(){return lateFeePercentage;} public void setLateFeePercentage(BigDecimal lateFeePercentage){this.lateFeePercentage=lateFeePercentage;}
 public Integer getDueDays(){return dueDays;} public void setDueDays(Integer dueDays){this.dueDays=dueDays;}
}
