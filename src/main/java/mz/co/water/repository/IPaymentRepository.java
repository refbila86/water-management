package mz.co.water.repository;

import mz.co.water.entity.PaymentEntity;

import java.math.BigDecimal;
import java.util.List;

public interface IPaymentRepository
{
	PaymentEntity save(PaymentEntity e);

	PaymentEntity findById(Long id);

	List<PaymentEntity> findAll();

	void delete(Long id);

	List<PaymentEntity> findRecent(int max);

	BigDecimal sumByPeriod(int m, int y);
}
