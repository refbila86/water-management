package mz.co.water.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.*;
import mz.co.water.entity.enums.*;
import java.util.*;

@Entity
@Table(name = "water_connections")
@NamedQueries(
{ @NamedQuery(name = "WaterConnectionEntity.findAll", query = "SELECT c FROM WaterConnectionEntity c ORDER BY c.connectionNumber"),
		@NamedQuery(name = "WaterConnectionEntity.findByCustomer", query = "SELECT c FROM WaterConnectionEntity c WHERE c.customer.id=:customerId ORDER BY c.connectionNumber"),
		@NamedQuery(name = "WaterConnectionEntity.countByStatus", query = "SELECT COUNT(c) FROM WaterConnectionEntity c WHERE c.status=:status") })
public class WaterConnectionEntity implements Serializable
{
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "connection_number")
	private String connectionNumber;
	
	@Column(name = "contract_number")
	private String contractNumber;
	
	@Column(name = "address")
	private String address;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "status")
	private ConnectionStatusEnum status;
	
	@Column(name = "connection_date")
	private LocalDate connectionDate;
	
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "customer_id", nullable = false)
	private CustomerEntity customer;

	public CustomerEntity getCustomer()
	{
		return customer;
	}

	public void setCustomer(CustomerEntity customer)
	{
		this.customer = customer;
	}

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "zone_id")
	private ZoneEntity zone;

	public ZoneEntity getZone()
	{
		return zone;
	}

	public void setZone(ZoneEntity zone)
	{
		this.zone = zone;
	}

	@PrePersist
	public void prePersist()
	{
		if (createdAt == null)
			createdAt = LocalDateTime.now();
		if (status == null)
			status = ConnectionStatusEnum.ACTIVE;
	}

	public Long getId()
	{
		return id;
	}

	public void setId(Long id)
	{
		this.id = id;
	}

	public String getConnectionNumber()
	{
		return connectionNumber;
	}

	public void setConnectionNumber(String connectionNumber)
	{
		this.connectionNumber = connectionNumber;
	}

	public String getContractNumber()
	{
		return contractNumber;
	}

	public void setContractNumber(String contractNumber)
	{
		this.contractNumber = contractNumber;
	}

	public String getAddress()
	{
		return address;
	}

	public void setAddress(String address)
	{
		this.address = address;
	}

	public ConnectionStatusEnum getStatus()
	{
		return status;
	}

	public void setStatus(ConnectionStatusEnum status)
	{
		this.status = status;
	}

	public LocalDate getConnectionDate()
	{
		return connectionDate;
	}

	public void setConnectionDate(LocalDate connectionDate)
	{
		this.connectionDate = connectionDate;
	}

	public LocalDateTime getCreatedAt()
	{
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt)
	{
		this.createdAt = createdAt;
	}
}
