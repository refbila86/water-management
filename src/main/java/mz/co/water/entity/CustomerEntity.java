package mz.co.water.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.*;
import mz.co.water.entity.enums.*;
import java.util.*;

@Entity
@Table(name = "customers")
@NamedQueries(
{ @NamedQuery(name = "CustomerEntity.findAll", query = "SELECT c FROM CustomerEntity c ORDER BY c.customerNumber"),
		@NamedQuery(name = "CustomerEntity.countActive", query = "SELECT COUNT(c) FROM CustomerEntity c WHERE c.active=true"),
		@NamedQuery(name = "CustomerEntity.maxCustomerNumber", query = "SELECT MAX(c.customerNumber) FROM CustomerEntity c") })
public class CustomerEntity implements Serializable
{
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
 
	@Column(name = "customer_number", unique = true)
	private String customerNumber;
	
	@Column(name = "name")
	private String name;
	
	@Column(name = "nuit")
	private String nuit;
	
	@Column(name = "phone")
	private String phone;
	
	@Column(name = "email")
	private String email;
	
	@Column(name = "address")
	private String address;
	
	@Column(name = "active")
	private Boolean active;
	
	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@PrePersist
	public void prePersist()
	{
		if (createdAt == null)
			createdAt = LocalDateTime.now();
		if (active == null)
			active = true;
	}

	public Long getId()
	{
		return id;
	}

	public void setId(Long id)
	{
		this.id = id;
	}

 
	public String getName()
	{
		return name;
	}

	public void setName(String name)
	{
		this.name = name;
	}

	public String getNuit()
	{
		return nuit;
	}

	public void setNuit(String nuit)
	{
		this.nuit = nuit;
	}

	public String getPhone()
	{
		return phone;
	}

	public void setPhone(String phone)
	{
		this.phone = phone;
	}

	public String getEmail()
	{
		return email;
	}

	public void setEmail(String email)
	{
		this.email = email;
	}

	public String getAddress()
	{
		return address;
	}

	public void setAddress(String address)
	{
		this.address = address;
	}

	public Boolean getActive()
	{
		return active;
	}

	public void setActive(Boolean active)
	{
		this.active = active;
	}

	public LocalDateTime getCreatedAt()
	{
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt)
	{
		this.createdAt = createdAt;
	}

	public String getCustomerNumber()
	{
		return customerNumber;
	}

	public void setCustomerNumber(String customerNumber)
	{
		this.customerNumber = customerNumber;
	}
 
}
