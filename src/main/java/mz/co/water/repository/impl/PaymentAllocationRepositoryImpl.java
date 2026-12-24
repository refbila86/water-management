package mz.co.water.repository.impl;
import mz.co.water.repository.IPaymentAllocationRepository;
import mz.co.water.entity.PaymentAllocationEntity; import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional; import jakarta.persistence.*; import java.util.List;
@Repository public class PaymentAllocationRepositoryImpl implements IPaymentAllocationRepository{
 @PersistenceContext private EntityManager em;
 @Override @Transactional public PaymentAllocationEntity save(PaymentAllocationEntity e){if(e.getId()==null){em.persist(e);return e;}return em.merge(e);}
 @Override public PaymentAllocationEntity findById(Long id){return id==null?null:em.find(PaymentAllocationEntity.class,id);}
 @Override @Transactional public void delete(Long id){PaymentAllocationEntity e=findById(id);if(e!=null)em.remove(e);}
}
