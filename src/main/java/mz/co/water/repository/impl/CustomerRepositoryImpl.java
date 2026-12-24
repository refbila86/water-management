package mz.co.water.repository.impl;
import mz.co.water.repository.ICustomerRepository;
import mz.co.water.entity.CustomerEntity; import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional; import jakarta.persistence.*; import java.util.List;
@Repository public class CustomerRepositoryImpl implements ICustomerRepository{
 @PersistenceContext private EntityManager em;
 @Override @Transactional public CustomerEntity save(CustomerEntity e){if(e.getId()==null){em.persist(e);return e;}return em.merge(e);}
 @Override public CustomerEntity findById(Long id){return id==null?null:em.find(CustomerEntity.class,id);}
 @Override public List<CustomerEntity> findAll(){return em.createNamedQuery("CustomerEntity.findAll",CustomerEntity.class).getResultList();}
 @Override @Transactional public void delete(Long id){CustomerEntity e=findById(id);if(e!=null)em.remove(e);}
 @Override public Long countActive(){return em.createNamedQuery("CustomerEntity.countActive",Long.class).getSingleResult();}
 @Override public Long maxCustomerNumber(){return em.createNamedQuery("CustomerEntity.maxCustomerNumber",Long.class).getSingleResult();}
}
