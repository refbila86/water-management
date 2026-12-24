package mz.co.water.controller.bean;

import java.io.Serializable;
import java.time.Year;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import mz.co.water.entity.CustomerEntity;
import mz.co.water.service.ICustomerService;

@Component("customerBean")
@Scope("session")
public class CustomerBean implements Serializable
{

	private static final long serialVersionUID = 1L;

	@Autowired
	private ICustomerService service;

	private CustomerEntity entity = new CustomerEntity();

	private List<CustomerEntity> list = new ArrayList<>();

	@PostConstruct
	public void init()
	{
		load();
	}

	public void load()
	{
		list = service.findAll();
	}

	public String create()
	{
		entity = new CustomerEntity();
		entity.setCustomerNumber(generateCustomerNumber());
		return "customers-include?faces-redirect=true";
	}

	public String edit(CustomerEntity item)
	{
		entity = item;
		return "customer-include?faces-redirect=true";
	}

	public String save()
	{
		if (entity.getCustomerNumber() == null || entity.getCustomerNumber().isBlank())
		{
			entity.setCustomerNumber(generateCustomerNumber());
		}

		service.save(entity);
		load();

		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso", "Cliente guardado com sucesso!"));

		entity = new CustomerEntity();
		return "customers?faces-redirect=true";
	}

	public void delete(CustomerEntity item)
	{
		service.delete(item.getId());
		load();

		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Sucesso", "Cliente eliminado com sucesso!"));
	}

	private String generateCustomerNumber()
	{
		String prefix = "CLI-" + Year.now().getValue() + "-";

		long totalThisYear = list.stream().filter(c -> c.getCustomerNumber() != null && c.getCustomerNumber().startsWith(prefix)).count();

		return prefix + String.format("%04d", totalThisYear + 1);
	}

	public CustomerEntity getEntity()
	{
		return entity;
	}

	public void setEntity(CustomerEntity entity)
	{
		this.entity = entity;
	}

	public List<CustomerEntity> getList()
	{
		return list;
	}

	public void setList(List<CustomerEntity> list)
	{
		this.list = list;
	}
}