package mz.co.water.entity;
import jakarta.persistence.*; import java.io.Serializable; import java.math.BigDecimal; import java.time.*; import mz.co.water.entity.enums.*; import java.util.*;
@Entity @Table(name="user_accounts")
@NamedQueries({@NamedQuery(name="UserAccountEntity.findAll",query="SELECT u FROM UserAccountEntity u ORDER BY u.name"),@NamedQuery(name="UserAccountEntity.findByUsername",query="SELECT u FROM UserAccountEntity u WHERE u.username=:username")})
public class UserAccountEntity implements Serializable{
 private static final long serialVersionUID=1L;
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(name="name") private String name;
 @Column(name="username") private String username;
 @Column(name="email") private String email;
 @Column(name="password") private String password;
 @Enumerated(EnumType.STRING) @Column(name="role") private RoleEnum role;
 @Column(name="active") private Boolean active;
 @Column(name="created_at") private LocalDateTime createdAt;
 @Column(name="last_login_at") private LocalDateTime lastLoginAt;
 @PrePersist public void prePersist(){if(createdAt==null)createdAt=LocalDateTime.now(); if(active==null)active=true;}

 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getName(){return name;} public void setName(String name){this.name=name;}
 public String getUsername(){return username;} public void setUsername(String username){this.username=username;}
 public String getEmail(){return email;} public void setEmail(String email){this.email=email;}
 public String getPassword(){return password;} public void setPassword(String password){this.password=password;}
 public RoleEnum getRole(){return role;} public void setRole(RoleEnum role){this.role=role;}
 public Boolean getActive(){return active;} public void setActive(Boolean active){this.active=active;}
 public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime createdAt){this.createdAt=createdAt;}
 public LocalDateTime getLastLoginAt(){return lastLoginAt;} public void setLastLoginAt(LocalDateTime lastLoginAt){this.lastLoginAt=lastLoginAt;}
}
