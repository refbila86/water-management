package mz.co.water.entity;
import jakarta.persistence.*; import java.io.Serializable; import java.math.BigDecimal; import java.time.*; import mz.co.water.entity.enums.*; import java.util.*;
@Entity @Table(name="meter_readings")
@NamedQueries({@NamedQuery(name="MeterReadingEntity.findAll",query="SELECT r FROM MeterReadingEntity r ORDER BY r.year DESC,r.month DESC"),
@NamedQuery(name="MeterReadingEntity.findLastByConnection",query="SELECT r FROM MeterReadingEntity r WHERE r.connection.id=:connectionId ORDER BY r.year DESC,r.month DESC,r.id DESC"),
@NamedQuery(name="MeterReadingEntity.findByConnectionAndPeriod",query="SELECT r FROM MeterReadingEntity r WHERE r.connection.id=:connectionId AND r.month=:month AND r.year=:year")})
public class MeterReadingEntity implements Serializable{
 private static final long serialVersionUID=1L;
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="month") private Integer month;
 @Column(name="year") private Integer year;
 @Column(name="previous_reading") private BigDecimal previousReading;
 @Column(name="current_reading") private BigDecimal currentReading;
 @Column(name="consumption") private BigDecimal consumption;
 @Column(name="reading_date") private LocalDate readingDate;
 @Column(name="reader_name") private String readerName;
 @Column(name="estimated") private Boolean estimated;
 @Column(name="meter_changed") private Boolean meterChanged;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="connection_id",nullable=false) private WaterConnectionEntity connection;
 public WaterConnectionEntity getConnection(){return connection;} public void setConnection(WaterConnectionEntity connection){this.connection=connection;}
 @PrePersist @PreUpdate public void calculate(){consumption=(currentReading==null?BigDecimal.ZERO:currentReading).subtract(previousReading==null?BigDecimal.ZERO:previousReading); if(consumption.signum()<0)consumption=BigDecimal.ZERO;}

 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public Integer getMonth(){return month;} public void setMonth(Integer month){this.month=month;}
 public Integer getYear(){return year;} public void setYear(Integer year){this.year=year;}
 public BigDecimal getPreviousReading(){return previousReading;} public void setPreviousReading(BigDecimal previousReading){this.previousReading=previousReading;}
 public BigDecimal getCurrentReading(){return currentReading;} public void setCurrentReading(BigDecimal currentReading){this.currentReading=currentReading;}
 public BigDecimal getConsumption(){return consumption;} public void setConsumption(BigDecimal consumption){this.consumption=consumption;}
 public LocalDate getReadingDate(){return readingDate;} public void setReadingDate(LocalDate readingDate){this.readingDate=readingDate;}
 public String getReaderName(){return readerName;} public void setReaderName(String readerName){this.readerName=readerName;}
 public Boolean getMeterChanged(){return meterChanged;} public void setMeterChanged(Boolean meterChanged){this.meterChanged=meterChanged;}
 public Boolean getEstimated(){return estimated;} public void setEstimated(Boolean estimated){this.estimated=estimated;}
}
