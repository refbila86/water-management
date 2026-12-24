package mz.co.water.repository.impl;
import mz.co.water.repository.IInvoiceItemRepository;
import mz.co.water.entity.InvoiceItemEntity; import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional; import jakarta.persistence.*; import java.util.List;
@Repository public class InvoiceItemRepositoryImpl implements IInvoiceItemRepository{
 @PersistenceContext private EntityManager em;
 @Override @Transactional public InvoiceItemEntity save(InvoiceItemEntity e){if(e.getId()==null){em.persist(e);return e;}return em.merge(e);}
 @Override public InvoiceItemEntity findById(Long id){return id==null?null:em.find(InvoiceItemEntity.class,id);}
 @Override @Transactional public void delete(Long id){InvoiceItemEntity e=findById(id);if(e!=null)em.remove(e);}
}
