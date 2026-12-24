package mz.co.water.repository.impl;
import mz.co.water.repository.IZoneRepository;
import mz.co.water.entity.ZoneEntity; import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional; import jakarta.persistence.*; import java.util.List;
@Repository public class ZoneRepositoryImpl implements IZoneRepository{
 @PersistenceContext private EntityManager em;
 @Override @Transactional public ZoneEntity save(ZoneEntity e){if(e.getId()==null){em.persist(e);return e;}return em.merge(e);}
 @Override public ZoneEntity findById(Long id){return id==null?null:em.find(ZoneEntity.class,id);}
 @Override public List<ZoneEntity> findAll(){return em.createNamedQuery("ZoneEntity.findAll",ZoneEntity.class).getResultList();}
 @Override @Transactional public void delete(Long id){ZoneEntity e=findById(id);if(e!=null)em.remove(e);}
 @Override public Long countActive(){return em.createNamedQuery("ZoneEntity.countActive",Long.class).getSingleResult();}
}
