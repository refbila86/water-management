package mz.co.water.repository.impl;
import mz.co.water.repository.IMeterRepository;
import mz.co.water.entity.MeterEntity; import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional; import jakarta.persistence.*; import java.util.List;
@Repository public class MeterRepositoryImpl implements IMeterRepository{
 @PersistenceContext private EntityManager em;
 @Override @Transactional public MeterEntity save(MeterEntity e){if(e.getId()==null){em.persist(e);return e;}return em.merge(e);}
 @Override public MeterEntity findById(Long id){return id==null?null:em.find(MeterEntity.class,id);}
 @Override public List<MeterEntity> findAll(){return em.createNamedQuery("MeterEntity.findAll",MeterEntity.class).getResultList();}
 @Override @Transactional public void delete(Long id){MeterEntity e=findById(id);if(e!=null)em.remove(e);}
}
