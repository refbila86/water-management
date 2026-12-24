package mz.co.water.service;

import mz.co.water.entity.*;
import mz.co.water.entity.enums.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IDashboardService
{
	long getTotalCustomers();
	long getTotalZones();
	long getActiveConnections();
	long getSuspendedConnections();
	long getTotalInvoices();
	long getOverdueInvoices();
	BigDecimal getTotalBilled();
	BigDecimal getTotalReceived();
	BigDecimal getTotalDebt();
	BigDecimal getMonthConsumption();
	BigDecimal getMonthBilled();
	BigDecimal getMonthReceived();
	List<InvoiceEntity> getRecentInvoices();
	List<PaymentEntity> getRecentPayments();
}
