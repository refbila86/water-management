package mz.co.water.service;

import mz.co.water.entity.*;
import mz.co.water.entity.enums.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

public interface IInvoiceService
{
	List<InvoiceEntity> findAll();
	InvoiceEntity findById(Long id);
	List<InvoiceEntity> findByConnection(Long id);
	List<InvoiceEntity> findUnpaidByConnection(Long id);
	InvoiceEntity issue(WaterConnectionEntity connection,Integer month,Integer year,BigDecimal currentReading,
   Map<InvoiceItemTypeEnum,BigDecimal> charges,String observations,UserAccountEntity createdBy);
	InvoiceEntity issue(WaterConnectionEntity connection,Integer month,Integer year,BigDecimal currentReading,Map<InvoiceItemTypeEnum,BigDecimal> charges,String observations,UserAccountEntity createdBy,boolean meterChanged);
	void cancel(Long id,String reason);
	BigDecimal getConnectionBalance(Long connectionId);
	int applyLateFees();
	void delete(Long id);
}
