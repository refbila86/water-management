package mz.co.water.entity.dto;

import mz.co.water.entity.*;

public final class DtoMapper
{
	private DtoMapper()
	{
	}

	public static CustomerDTO toCustomerDTO(CustomerEntity e)
	{
		CustomerDTO d = new CustomerDTO();
		d.setId(e.getId());
		d.setCustomerNumber(e.getCustomerNumber());
		d.setName(e.getName());
		d.setPhone(e.getPhone());
		d.setAddress(e.getAddress());
		d.setActive(e.getActive());
		return d;
	}

	public static WaterConnectionDTO toWaterConnectionDTO(WaterConnectionEntity e)
	{
		WaterConnectionDTO d = new WaterConnectionDTO();
		d.setId(e.getId());
		d.setConnectionNumber(e.getConnectionNumber());
		if (e.getCustomer() != null)
		{
			d.setCustomerId(e.getCustomer().getId());
			d.setCustomerName(e.getCustomer().getName());
		}
		if (e.getZone() != null)
			d.setZoneName(e.getZone().getName());
		d.setStatus(e.getStatus() == null ? null : e.getStatus().name());
		return d;
	}

	public static InvoiceDTO toInvoiceDTO(InvoiceEntity e)
	{
		InvoiceDTO d = new InvoiceDTO();
		d.setId(e.getId());
		d.setInvoiceNumber(e.getInvoiceNumber());
		if (e.getConnection() != null)
		{
			d.setConnectionNumber(e.getConnection().getConnectionNumber());
			if (e.getConnection().getCustomer() != null)
				d.setCustomerName(e.getConnection().getCustomer().getName());
		}
		d.setMonth(e.getMonth());
		d.setYear(e.getYear());
		d.setConsumption(e.getConsumption());
		d.setTotalAmount(e.getTotalAmount());
		d.setPaidAmount(e.getPaidAmount());
		d.setBalance(e.getBalance());
		d.setStatus(e.getStatus() == null ? null : e.getStatus().name());
		d.setDueDate(e.getDueDate());
		return d;
	}

	public static PaymentDTO toPaymentDTO(PaymentEntity e)
	{
		PaymentDTO d = new PaymentDTO();
		d.setId(e.getId());
		if (e.getConnection() != null)
		{
			d.setConnectionNumber(e.getConnection().getConnectionNumber());
			if (e.getConnection().getCustomer() != null)
				d.setCustomerName(e.getConnection().getCustomer().getName());
		}
		d.setPaymentDate(e.getPaymentDate());
		d.setAmount(e.getAmount());
		d.setMethod(e.getMethod() == null ? null : e.getMethod().name());
		d.setReference(e.getReference());
		return d;
	}
}
