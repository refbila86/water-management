package mz.co.water.entity;
import jakarta.persistence.*; import java.io.Serializable; import java.math.BigDecimal; import java.time.*; import mz.co.water.entity.enums.*; import java.util.*;
@Entity @Table(name="payment_allocations")
@NamedQueries({@NamedQuery(name="PaymentAllocationEntity.findByPayment",query="SELECT a FROM PaymentAllocationEntity a WHERE a.payment.id=:paymentId")})
public class PaymentAllocationEntity implements Serializable{
 private static final long serialVersionUID=1L;
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="amount") private BigDecimal amount;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="payment_id",nullable=false) private PaymentEntity payment;
 public PaymentEntity getPayment(){return payment;} public void setPayment(PaymentEntity payment){this.payment=payment;}
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="invoice_id",nullable=false) private InvoiceEntity invoice;
 public InvoiceEntity getInvoice(){return invoice;} public void setInvoice(InvoiceEntity invoice){this.invoice=invoice;}

 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal amount){this.amount=amount;}
}
