package mz.co.water.repository.impl;
import mz.co.water.repository.IMeterReadingRepository;
import mz.co.water.entity.MeterReadingEntity; import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional; import jakarta.persistence.*; import java.util.List;
@Repository public class MeterReadingRepositoryImpl implements IMeterReadingRepository{
 @PersistenceContext private EntityManager em;
 @Override @Transactional public MeterReadingEntity save(MeterReadingEntity e){if(e.getId()==null){em.persist(e);return e;}return em.merge(e);}
 @Override public MeterReadingEntity findById(Long id){return id==null?null:em.find(MeterReadingEntity.class,id);}
 @Override public List<MeterReadingEntity> findAll(){return em.createNamedQuery("MeterReadingEntity.findAll",MeterReadingEntity.class).getResultList();}
 @Override @Transactional public void delete(Long id){MeterReadingEntity e=findById(id);if(e!=null)em.remove(e);}

 @Override public MeterReadingEntity findLastByConnection(Long id){List<MeterReadingEntity> l=em.createNamedQuery("MeterReadingEntity.findLastByConnection",MeterReadingEntity.class).setParameter("connectionId",id).setMaxResults(1).getResultList();return l.isEmpty()?null:l.get(0);}
}
