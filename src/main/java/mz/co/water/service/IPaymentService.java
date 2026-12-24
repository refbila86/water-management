package mz.co.water.service;

import mz.co.water.entity.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IPaymentService
{
	List<PaymentEntity> findAll();
	PaymentEntity receive(WaterConnectionEntity connection,BigDecimal amount,mz.co.water.entity.enums.PaymentMethodEnum method,String reference,UserAccountEntity receivedBy);
}
