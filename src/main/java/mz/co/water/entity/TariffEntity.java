package mz.co.water.entity;
import jakarta.persistence.*; import java.io.Serializable; import java.math.BigDecimal; import java.time.*; import mz.co.water.entity.enums.*; import java.util.*;
@Entity @Table(name="tariffs")
@NamedQueries({@NamedQuery(name="TariffEntity.findAll",query="SELECT t FROM TariffEntity t ORDER BY t.validFrom DESC"),@NamedQuery(name="TariffEntity.findActive",query="SELECT t FROM TariffEntity t WHERE t.active=true ORDER BY t.validFrom DESC")})
public class TariffEntity implements Serializable{
 private static final long serialVersionUID=1L;
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="description") private String description;
 @Column(name="unit_price") private BigDecimal unitPrice;
 @Column(name="minimum_billable") private BigDecimal minimumBillable;
 @Column(name="valid_from") private LocalDate validFrom;
 @Column(name="active") private Boolean active;

 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
 public BigDecimal getUnitPrice(){return unitPrice;} public void setUnitPrice(BigDecimal unitPrice){this.unitPrice=unitPrice;}
 public BigDecimal getMinimumBillable(){return minimumBillable;} public void setMinimumBillable(BigDecimal minimumBillable){this.minimumBillable=minimumBillable;}
 public LocalDate getValidFrom(){return validFrom;} public void setValidFrom(LocalDate validFrom){this.validFrom=validFrom;}
 public Boolean getActive(){return active;} public void setActive(Boolean active){this.active=active;}
}
