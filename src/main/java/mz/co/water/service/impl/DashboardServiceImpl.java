package mz.co.water.service.impl;

import mz.co.water.service.IDashboardService;
import mz.co.water.entity.*;
import mz.co.water.entity.enums.*;
import mz.co.water.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class DashboardServiceImpl implements IDashboardService
{
	private final ICustomerRepository customerRepository;
	private final IZoneRepository zoneRepository;
	private final IWaterConnectionRepository connectionRepository;
	private final IInvoiceRepository invoiceRepository;
	private final IPaymentRepository paymentRepository;

	public DashboardServiceImpl(ICustomerRepository c, IZoneRepository z, IWaterConnectionRepository w, IInvoiceRepository i, IPaymentRepository p)
	{
		customerRepository = c;
		zoneRepository = z;
		connectionRepository = w;
		invoiceRepository = i;
		paymentRepository = p;
	}

	@Transactional(readOnly = true)
	@Override
	public long getTotalCustomers()
	{
		return customerRepository.countActive();
	}

	@Transactional(readOnly = true)
	@Override
	public long getTotalZones()
	{
		return zoneRepository.countActive();
	}

	@Transactional(readOnly = true)
	@Override
	public long getActiveConnections()
	{
		return connectionRepository.countByStatus(ConnectionStatusEnum.ACTIVE);
	}

	@Transactional(readOnly = true)
	@Override
	public long getSuspendedConnections()
	{
		return connectionRepository.countByStatus(ConnectionStatusEnum.SUSPENDED);
	}

	@Transactional(readOnly = true)
	@Override
	public long getTotalInvoices()
	{
		return invoiceRepository.countAll();
	}

	@Transactional(readOnly = true)
	@Override
	public long getOverdueInvoices()
	{
		return invoiceRepository.countOverdue();
	}

	@Transactional(readOnly = true)
	@Override
	public BigDecimal getTotalBilled()
	{
		return invoiceRepository.sumTotal();
	}

	@Transactional(readOnly = true)
	@Override
	public BigDecimal getTotalReceived()
	{
		return invoiceRepository.sumPaid();
	}

	@Transactional(readOnly = true)
	@Override
	public BigDecimal getTotalDebt()
	{
		return getTotalBilled().subtract(getTotalReceived());
	}

	@Transactional(readOnly = true)
	@Override
	public BigDecimal getMonthConsumption()
	{
		LocalDate n = LocalDate.now();
		return invoiceRepository.sumConsumptionByPeriod(n.getMonthValue(), n.getYear());
	}

	@Transactional(readOnly = true)
	@Override
	public BigDecimal getMonthBilled()
	{
		LocalDate n = LocalDate.now();
		return invoiceRepository.sumTotalByPeriod(n.getMonthValue(), n.getYear());
	}

	@Transactional(readOnly = true)
	@Override
	public BigDecimal getMonthReceived()
	{
		LocalDate n = LocalDate.now();
		return paymentRepository.sumByPeriod(n.getMonthValue(), n.getYear());
	}

	@Transactional(readOnly = true)
	@Override
	public List<InvoiceEntity> getRecentInvoices()
	{
		return invoiceRepository.findRecent(10);
	}

	@Transactional(readOnly = true)
	@Override
	public List<PaymentEntity> getRecentPayments()
	{
		return paymentRepository.findRecent(10);
	}
}
