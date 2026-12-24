package mz.co.water.repository;

import mz.co.water.entity.InvoiceEntity;
import java.math.BigDecimal;
import java.util.List;

public interface IInvoiceRepository
{
	InvoiceEntity save(InvoiceEntity e);

	InvoiceEntity findById(Long id);

	List<InvoiceEntity> findAll();

	void delete(Long id);

	List<InvoiceEntity> findByConnection(Long id);

	List<InvoiceEntity> findUnpaidByConnection(Long id);

	List<InvoiceEntity> findByConnectionAndPeriod(Long id, Integer m, Integer y);

	Long maxInvoiceNumber();

	Long countAll();

	Long countOverdue();

	List<InvoiceEntity> findRecent(int max);

	BigDecimal sumTotal();

	BigDecimal sumPaid();

	BigDecimal sumConsumptionByPeriod(int m, int y);

	BigDecimal sumTotalByPeriod(int m, int y);
}