package mz.co.water.repository.impl;
import mz.co.water.repository.IWaterConnectionRepository;
import mz.co.water.entity.WaterConnectionEntity; import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional; import jakarta.persistence.*; import java.util.List;
@Repository public class WaterConnectionRepositoryImpl implements IWaterConnectionRepository{
 @PersistenceContext private EntityManager em;
 @Override @Transactional public WaterConnectionEntity save(WaterConnectionEntity e){if(e.getId()==null){em.persist(e);return e;}return em.merge(e);}
 @Override public WaterConnectionEntity findById(Long id){return id==null?null:em.find(WaterConnectionEntity.class,id);}
 @Override public List<WaterConnectionEntity> findAll(){return em.createNamedQuery("WaterConnectionEntity.findAll",WaterConnectionEntity.class).getResultList();}
 @Override @Transactional public void delete(Long id){WaterConnectionEntity e=findById(id);if(e!=null)em.remove(e);}

 @Override public List<WaterConnectionEntity> findByCustomer(Long id){return em.createNamedQuery("WaterConnectionEntity.findByCustomer",WaterConnectionEntity.class).setParameter("customerId",id).getResultList();}
 @Override public Long countByStatus(mz.co.water.entity.enums.ConnectionStatusEnum s){return em.createNamedQuery("WaterConnectionEntity.countByStatus",Long.class).setParameter("status",s).getResultList().stream().findFirst().orElse(0L);}
}
