package mz.co.water.repository;

import mz.co.water.entity.InvoiceItemEntity;
import java.util.List;

public interface IInvoiceItemRepository
{
	InvoiceItemEntity save(InvoiceItemEntity e);
	InvoiceItemEntity findById(Long id);
	void delete(Long id);
}
