package mz.co.water.repository.impl;

import mz.co.water.repository.IInvoiceRepository;
import mz.co.water.entity.InvoiceEntity;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;

@Repository
public class InvoiceRepositoryImpl implements IInvoiceRepository
{
	@PersistenceContext
	private EntityManager em;

	@Override
	@Transactional
	public InvoiceEntity save(InvoiceEntity e)
	{
		if (e.getId() == null)
		{
			em.persist(e);
			return e;
		}
		return em.merge(e);
	}

	@Override
	public InvoiceEntity findById(Long id)
	{
		return id == null ? null : em.find(InvoiceEntity.class, id);
	}

	@Override
	public List<InvoiceEntity> findAll()
	{
		return em.createNamedQuery("InvoiceEntity.findAll", InvoiceEntity.class).getResultList();
	}

	@Override
	@Transactional
	public void delete(Long id)
	{
		InvoiceEntity e = findById(id);
		if (e != null)
			em.remove(e);
	}

	@Override
	public List<InvoiceEntity> findByConnection(Long id)
	{
		return em.createNamedQuery("InvoiceEntity.findByConnection", InvoiceEntity.class)
				.setParameter("connectionId", id).getResultList();
	}

	@Override
	public List<InvoiceEntity> findUnpaidByConnection(Long id)
	{
		return em.createNamedQuery("InvoiceEntity.findUnpaidByConnection", InvoiceEntity.class)
				.setParameter("connectionId", id).getResultList();
	}

	@Override
	public List<InvoiceEntity> findByConnectionAndPeriod(Long id, Integer m, Integer y)
	{
		return em.createNamedQuery("InvoiceEntity.findByConnectionAndPeriod", InvoiceEntity.class)
				.setParameter("connectionId", id).setParameter("month", m)
				.setParameter("year", y).getResultList();
	}

	@Override
	public Long maxInvoiceNumber()
	{
		return em.createNamedQuery("InvoiceEntity.maxInvoiceNumber", Long.class).getSingleResult();
	}

	@Override
	public Long countAll()
	{
		return em.createNamedQuery("InvoiceEntity.countAll", Long.class).getSingleResult();
	}

	@Override
	public Long countOverdue()
	{
		return em.createNamedQuery("InvoiceEntity.countOverdue", Long.class)
				.setParameter("today", java.time.LocalDate.now()).getSingleResult();
	}

	@Override
	public List<InvoiceEntity> findRecent(int max)
	{
		return em.createNamedQuery("InvoiceEntity.findRecent", InvoiceEntity.class)
				.setMaxResults(max).getResultList();
	}

	@Override
	public BigDecimal sumTotal()
	{
		return em.createNamedQuery("InvoiceEntity.sumTotal", BigDecimal.class).getSingleResult();
	}

	@Override
	public BigDecimal sumPaid()
	{
		return em.createNamedQuery("InvoiceEntity.sumPaid", BigDecimal.class).getSingleResult();
	}

	@Override
	public BigDecimal sumConsumptionByPeriod(int m, int y)
	{
		return em.createNamedQuery("InvoiceEntity.sumConsumptionByPeriod", BigDecimal.class)
				.setParameter("month", m).setParameter("year", y).getSingleResult();
	}

	@Override
	public BigDecimal sumTotalByPeriod(int m, int y)
	{
		return em.createNamedQuery("InvoiceEntity.sumTotalByPeriod", BigDecimal.class)
				.setParameter("month", m).setParameter("year", y).getSingleResult();
	}
}