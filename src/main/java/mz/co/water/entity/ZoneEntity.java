package mz.co.water.entity;
import jakarta.persistence.*; import java.io.Serializable; import java.math.BigDecimal; import java.time.*; import mz.co.water.entity.enums.*; import java.util.*;
@Entity @Table(name="zones")
@NamedQueries({@NamedQuery(name="ZoneEntity.findAll",query="SELECT z FROM ZoneEntity z ORDER BY z.name"),@NamedQuery(name="ZoneEntity.countActive",query="SELECT COUNT(z) FROM ZoneEntity z WHERE z.active=true")})
public class ZoneEntity implements Serializable{
 private static final long serialVersionUID=1L;
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="code") private String code;
 @Column(name="name") private String name;
 @Column(name="location") private String location;
 @Column(name="active") private Boolean active;

 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getCode(){return code;} public void setCode(String code){this.code=code;}
 public String getName(){return name;} public void setName(String name){this.name=name;}
 public String getLocation(){return location;} public void setLocation(String location){this.location=location;}
 public Boolean getActive(){return active;} public void setActive(Boolean active){this.active=active;}
}
