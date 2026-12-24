package mz.co.water.entity;
import jakarta.persistence.*; import java.io.Serializable; import java.math.BigDecimal; import java.time.*; import mz.co.water.entity.enums.*; import java.util.*;
@Entity @Table(name="payments")
@NamedQueries({@NamedQuery(name="PaymentEntity.findAll",query="SELECT p FROM PaymentEntity p ORDER BY p.paymentDate DESC,p.id DESC"),
@NamedQuery(name="PaymentEntity.sumByPeriod",query="SELECT COALESCE(SUM(p.amount),0) FROM PaymentEntity p WHERE MONTH(p.paymentDate)=:month AND YEAR(p.paymentDate)=:year"),
@NamedQuery(name="PaymentEntity.findRecent",query="SELECT p FROM PaymentEntity p ORDER BY p.createdAt DESC")})
public class PaymentEntity implements Serializable{
 private static final long serialVersionUID=1L;
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="payment_date") private LocalDate paymentDate;
 @Column(name="amount") private BigDecimal amount;
 @Enumerated(EnumType.STRING) @Column(name="method") private PaymentMethodEnum method;
 @Column(name="reference") private String reference;
 @Column(name="created_at") private LocalDateTime createdAt;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="connection_id",nullable=false) private WaterConnectionEntity connection;
 public WaterConnectionEntity getConnection(){return connection;} public void setConnection(WaterConnectionEntity connection){this.connection=connection;}
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="received_by") private UserAccountEntity receivedBy;
 public UserAccountEntity getReceivedBy(){return receivedBy;} public void setReceivedBy(UserAccountEntity receivedBy){this.receivedBy=receivedBy;}

 @OneToMany(mappedBy="payment",cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.LAZY) private List<PaymentAllocationEntity> allocations=new ArrayList<>();
 public List<PaymentAllocationEntity> getAllocations(){return allocations;} public void setAllocations(List<PaymentAllocationEntity> a){allocations=a;}
 @PrePersist public void prePersist(){if(createdAt==null)createdAt=LocalDateTime.now();}

 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public LocalDate getPaymentDate(){return paymentDate;} public void setPaymentDate(LocalDate paymentDate){this.paymentDate=paymentDate;}
 public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal amount){this.amount=amount;}
 public PaymentMethodEnum getMethod(){return method;} public void setMethod(PaymentMethodEnum method){this.method=method;}
 public String getReference(){return reference;} public void setReference(String reference){this.reference=reference;}
 public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime createdAt){this.createdAt=createdAt;}
}
