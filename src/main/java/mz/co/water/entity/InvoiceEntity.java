package mz.co.water.entity;
import jakarta.persistence.*; import java.io.Serializable; import java.math.BigDecimal; import java.time.*; import mz.co.water.entity.enums.*; import java.util.*;
@Entity @Table(name="invoices")
@NamedQueries({
@NamedQuery(name="InvoiceEntity.findAll",query="SELECT i FROM InvoiceEntity i ORDER BY i.year DESC,i.month DESC,i.invoiceNumber DESC"),
@NamedQuery(name="InvoiceEntity.findByConnection",query="SELECT i FROM InvoiceEntity i WHERE i.connection.id=:connectionId ORDER BY i.year DESC,i.month DESC"),
@NamedQuery(name="InvoiceEntity.findByConnectionAndPeriod",query="SELECT i FROM InvoiceEntity i WHERE i.connection.id=:connectionId AND i.month=:month AND i.year=:year AND i.status<>mz.co.water.entity.enums.InvoiceStatusEnum.CANCELLED"),
@NamedQuery(name="InvoiceEntity.findUnpaidByConnection",query="SELECT i FROM InvoiceEntity i WHERE i.connection.id=:connectionId AND i.status IN (mz.co.water.entity.enums.InvoiceStatusEnum.ISSUED,mz.co.water.entity.enums.InvoiceStatusEnum.PARTIALLY_PAID,mz.co.water.entity.enums.InvoiceStatusEnum.OVERDUE) ORDER BY i.year ASC,i.month ASC"),
@NamedQuery(name="InvoiceEntity.maxInvoiceNumber",query="SELECT MAX(i.invoiceNumber) FROM InvoiceEntity i"),
@NamedQuery(name="InvoiceEntity.countAll",query="SELECT COUNT(i) FROM InvoiceEntity i WHERE i.status<>mz.co.water.entity.enums.InvoiceStatusEnum.CANCELLED"),
@NamedQuery(name="InvoiceEntity.countOverdue",query="SELECT COUNT(i) FROM InvoiceEntity i WHERE i.dueDate<:today AND i.totalAmount>i.paidAmount AND i.status<>mz.co.water.entity.enums.InvoiceStatusEnum.CANCELLED"),
@NamedQuery(name="InvoiceEntity.sumTotal",query="SELECT COALESCE(SUM(i.totalAmount),0) FROM InvoiceEntity i WHERE i.status<>mz.co.water.entity.enums.InvoiceStatusEnum.CANCELLED"),
@NamedQuery(name="InvoiceEntity.sumPaid",query="SELECT COALESCE(SUM(i.paidAmount),0) FROM InvoiceEntity i WHERE i.status<>mz.co.water.entity.enums.InvoiceStatusEnum.CANCELLED"),
@NamedQuery(name="InvoiceEntity.sumConsumptionByPeriod",query="SELECT COALESCE(SUM(i.consumption),0) FROM InvoiceEntity i WHERE i.month=:month AND i.year=:year"),
@NamedQuery(name="InvoiceEntity.sumTotalByPeriod",query="SELECT COALESCE(SUM(i.totalAmount),0) FROM InvoiceEntity i WHERE i.month=:month AND i.year=:year AND i.status<>mz.co.water.entity.enums.InvoiceStatusEnum.CANCELLED"),
@NamedQuery(name="InvoiceEntity.findRecent",query="SELECT i FROM InvoiceEntity i ORDER BY i.createdAt DESC")})
public class InvoiceEntity implements Serializable{
 private static final long serialVersionUID=1L;
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="invoice_number") private Long invoiceNumber;
 @Column(name="month") private Integer month;
 @Column(name="year") private Integer year;
 @Column(name="issue_date") private LocalDate issueDate;
 @Column(name="due_date") private LocalDate dueDate;
 @Column(name="previous_reading") private BigDecimal previousReading;
 @Column(name="current_reading") private BigDecimal currentReading;
 @Column(name="consumption") private BigDecimal consumption;
 @Column(name="unit_price") private BigDecimal unitPrice;
 @Column(name="minimum_billable") private BigDecimal minimumBillable;
 @Column(name="total_amount") private BigDecimal totalAmount;
 @Column(name="paid_amount") private BigDecimal paidAmount;
 @Enumerated(EnumType.STRING) @Column(name="status") private InvoiceStatusEnum status;
 @Column(name="observations") private String observations;
 @Column(name="cancel_reason") private String cancelReason;
 @Column(name="created_at") private LocalDateTime createdAt;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="connection_id",nullable=false) private WaterConnectionEntity connection;
 public WaterConnectionEntity getConnection(){return connection;} public void setConnection(WaterConnectionEntity connection){this.connection=connection;}
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="reading_id") private MeterReadingEntity reading;
 public MeterReadingEntity getReading(){return reading;} public void setReading(MeterReadingEntity reading){this.reading=reading;}
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="created_by") private UserAccountEntity createdBy;
 public UserAccountEntity getCreatedBy(){return createdBy;} public void setCreatedBy(UserAccountEntity createdBy){this.createdBy=createdBy;}

 @OneToMany(mappedBy="invoice",cascade=CascadeType.ALL,orphanRemoval=true,fetch=FetchType.LAZY) private List<InvoiceItemEntity> items=new ArrayList<>();
 public List<InvoiceItemEntity> getItems(){return items;} public void setItems(List<InvoiceItemEntity> items){this.items=items;}
 public void addItem(InvoiceItemEntity item){item.setInvoice(this);items.add(item);}
 public String getMonthName(){String[] m={"Janeiro","Fevereiro","Março","Abril","Maio","Junho","Julho","Agosto","Setembro","Outubro","Novembro","Dezembro"};return month!=null&&month>=1&&month<=12?m[month-1]:"";}
 public BigDecimal getBalance(){return nz(totalAmount).subtract(nz(paidAmount));}
 public BigDecimal getConsumptionAmount(){return items.stream().filter(i->i.getType()==InvoiceItemTypeEnum.CONSUMPTION).map(i->nz(i.getAmount())).reduce(BigDecimal.ZERO,BigDecimal::add);}
 private static BigDecimal nz(BigDecimal v){return v==null?BigDecimal.ZERO:v;}
 public void recalculate(){totalAmount=items.stream().map(i->nz(i.getAmount())).reduce(BigDecimal.ZERO,BigDecimal::add);
  if(status!=InvoiceStatusEnum.CANCELLED){ if(nz(paidAmount).compareTo(totalAmount)>=0&&totalAmount.signum()>0)status=InvoiceStatusEnum.PAID;
   else if(nz(paidAmount).signum()>0)status=InvoiceStatusEnum.PARTIALLY_PAID;
   else if(dueDate!=null&&dueDate.isBefore(LocalDate.now()))status=InvoiceStatusEnum.OVERDUE; else status=InvoiceStatusEnum.ISSUED;}}
 @PrePersist public void prePersist(){if(createdAt==null)createdAt=LocalDateTime.now(); if(paidAmount==null)paidAmount=BigDecimal.ZERO;}

 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public Long getInvoiceNumber(){return invoiceNumber;} public void setInvoiceNumber(Long invoiceNumber){this.invoiceNumber=invoiceNumber;}
 public Integer getMonth(){return month;} public void setMonth(Integer month){this.month=month;}
 public Integer getYear(){return year;} public void setYear(Integer year){this.year=year;}
 public LocalDate getIssueDate(){return issueDate;} public void setIssueDate(LocalDate issueDate){this.issueDate=issueDate;}
 public LocalDate getDueDate(){return dueDate;} public void setDueDate(LocalDate dueDate){this.dueDate=dueDate;}
 public BigDecimal getPreviousReading(){return previousReading;} public void setPreviousReading(BigDecimal previousReading){this.previousReading=previousReading;}
 public BigDecimal getCurrentReading(){return currentReading;} public void setCurrentReading(BigDecimal currentReading){this.currentReading=currentReading;}
 public BigDecimal getConsumption(){return consumption;} public void setConsumption(BigDecimal consumption){this.consumption=consumption;}
 public BigDecimal getUnitPrice(){return unitPrice;} public void setUnitPrice(BigDecimal unitPrice){this.unitPrice=unitPrice;}
 public BigDecimal getMinimumBillable(){return minimumBillable;} public void setMinimumBillable(BigDecimal minimumBillable){this.minimumBillable=minimumBillable;}
 public BigDecimal getTotalAmount(){return totalAmount;} public void setTotalAmount(BigDecimal totalAmount){this.totalAmount=totalAmount;}
 public BigDecimal getPaidAmount(){return paidAmount;} public void setPaidAmount(BigDecimal paidAmount){this.paidAmount=paidAmount;}
 public InvoiceStatusEnum getStatus(){return status;} public void setStatus(InvoiceStatusEnum status){this.status=status;}
 public String getObservations(){return observations;} public void setObservations(String observations){this.observations=observations;}
 public String getCancelReason(){return cancelReason;} public void setCancelReason(String cancelReason){this.cancelReason=cancelReason;}
 public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime createdAt){this.createdAt=createdAt;}
}
