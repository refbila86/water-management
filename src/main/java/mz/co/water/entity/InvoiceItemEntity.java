package mz.co.water.entity;
import jakarta.persistence.*; import java.io.Serializable; import java.math.BigDecimal; import java.time.*; import mz.co.water.entity.enums.*; import java.util.*;
@Entity @Table(name="invoice_items")
@NamedQueries({@NamedQuery(name="InvoiceItemEntity.findByInvoice",query="SELECT i FROM InvoiceItemEntity i WHERE i.invoice.id=:invoiceId")})
public class InvoiceItemEntity implements Serializable{
 private static final long serialVersionUID=1L;
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Enumerated(EnumType.STRING) @Column(name="type") private InvoiceItemTypeEnum type;
 @Column(name="description") private String description;
 @Column(name="quantity") private BigDecimal quantity;
 @Column(name="unit_price") private BigDecimal unitPrice;
 @Column(name="amount") private BigDecimal amount;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="invoice_id",nullable=false) private InvoiceEntity invoice;
 public InvoiceEntity getInvoice(){return invoice;} public void setInvoice(InvoiceEntity invoice){this.invoice=invoice;}
 @PrePersist @PreUpdate public void calculate(){if(amount==null)amount=(quantity==null?BigDecimal.ONE:quantity).multiply(unitPrice==null?BigDecimal.ZERO:unitPrice);}

 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public InvoiceItemTypeEnum getType(){return type;} public void setType(InvoiceItemTypeEnum type){this.type=type;}
 public String getDescription(){return description;} public void setDescription(String description){this.description=description;}
 public BigDecimal getQuantity(){return quantity;} public void setQuantity(BigDecimal quantity){this.quantity=quantity;}
 public BigDecimal getUnitPrice(){return unitPrice;} public void setUnitPrice(BigDecimal unitPrice){this.unitPrice=unitPrice;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal amount){this.amount=amount;}
}
