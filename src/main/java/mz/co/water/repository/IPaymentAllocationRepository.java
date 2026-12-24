package mz.co.water.repository;

import mz.co.water.entity.PaymentAllocationEntity;
import java.util.List;

public interface IPaymentAllocationRepository
{
	PaymentAllocationEntity save(PaymentAllocationEntity e);
	PaymentAllocationEntity findById(Long id);
	void delete(Long id);
}
