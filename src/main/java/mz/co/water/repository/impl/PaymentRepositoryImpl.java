package mz.co.water.repository.impl;

import mz.co.water.repository.IPaymentRepository;
import mz.co.water.entity.PaymentEntity;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.*;
import java.util.List;

@Repository
public class PaymentRepositoryImpl implements IPaymentRepository
{
	@PersistenceContext
	private EntityManager em;

	@Override
	@Transactional
	public PaymentEntity save(PaymentEntity e)
	{
		if (e.getId() == null)
		{
			em.persist(e);
			return e;
		}
		return em.merge(e);
	}

	@Override
	public PaymentEntity findById(Long id)
	{
		return id == null ? null : em.find(PaymentEntity.class, id);
	}

	@Override
	public List<PaymentEntity> findAll()
	{
		return em.createNamedQuery("PaymentEntity.findAll", PaymentEntity.class).getResultList();
	}

	@Override
	@Transactional
	public void delete(Long id)
	{
		PaymentEntity e = findById(id);
		if (e != null)
			em.remove(e);
	}

	@Override
	public java.math.BigDecimal sumByPeriod(int m, int y)
	{
		return em.createNamedQuery("PaymentEntity.sumByPeriod", java.math.BigDecimal.class).setParameter("month", m).setParameter("year", y).getSingleResult();
	}

	@Override
	public List<PaymentEntity> findRecent(int max)
	{
		return em.createNamedQuery("PaymentEntity.findRecent", PaymentEntity.class).setMaxResults(max).getResultList();
	}
}
