package mz.co.water.entity;
import jakarta.persistence.*; import java.io.Serializable; import java.math.BigDecimal; import java.time.*; import mz.co.water.entity.enums.*; import java.util.*;
@Entity @Table(name="meters")
@NamedQueries({@NamedQuery(name="MeterEntity.findAll",query="SELECT m FROM MeterEntity m ORDER BY m.meterNumber"),@NamedQuery(name="MeterEntity.findActiveByConnection",query="SELECT m FROM MeterEntity m WHERE m.connection.id=:connectionId AND m.active=true")})
public class MeterEntity implements Serializable{
 private static final long serialVersionUID=1L;
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="meter_number") private String meterNumber;
 @Column(name="brand") private String brand;
 @Column(name="installation_date") private LocalDate installationDate;
 @Column(name="initial_reading") private BigDecimal initialReading;
 @Column(name="active") private Boolean active;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="connection_id",nullable=false) private WaterConnectionEntity connection;
 public WaterConnectionEntity getConnection(){return connection;} public void setConnection(WaterConnectionEntity connection){this.connection=connection;}

 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getMeterNumber(){return meterNumber;} public void setMeterNumber(String meterNumber){this.meterNumber=meterNumber;}
 public String getBrand(){return brand;} public void setBrand(String brand){this.brand=brand;}
 public LocalDate getInstallationDate(){return installationDate;} public void setInstallationDate(LocalDate installationDate){this.installationDate=installationDate;}
 public BigDecimal getInitialReading(){return initialReading;} public void setInitialReading(BigDecimal initialReading){this.initialReading=initialReading;}
 public Boolean getActive(){return active;} public void setActive(Boolean active){this.active=active;}
}
