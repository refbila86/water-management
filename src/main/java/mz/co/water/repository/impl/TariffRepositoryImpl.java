package mz.co.water.repository.impl;
import mz.co.water.repository.ITariffRepository;
import mz.co.water.entity.TariffEntity; import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional; import jakarta.persistence.*; import java.util.List;
@Repository public class TariffRepositoryImpl implements ITariffRepository{
 @PersistenceContext private EntityManager em;
 @Override @Transactional public TariffEntity save(TariffEntity e){if(e.getId()==null){em.persist(e);return e;}return em.merge(e);}
 @Override public TariffEntity findById(Long id){return id==null?null:em.find(TariffEntity.class,id);}
 @Override public List<TariffEntity> findAll(){return em.createNamedQuery("TariffEntity.findAll",TariffEntity.class).getResultList();}
 @Override @Transactional public void delete(Long id){TariffEntity e=findById(id);if(e!=null)em.remove(e);}
 @Override public TariffEntity findActive(){List<TariffEntity> l=em.createNamedQuery("TariffEntity.findActive",TariffEntity.class).setMaxResults(1).getResultList();return l.isEmpty()?null:l.get(0);}
}
