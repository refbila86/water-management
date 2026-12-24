package mz.co.water.repository.impl;
import mz.co.water.repository.ICompanySettingsRepository;
import mz.co.water.entity.CompanySettingsEntity; import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional; import jakarta.persistence.*; import java.util.List;
@Repository public class CompanySettingsRepositoryImpl implements ICompanySettingsRepository{
 @PersistenceContext private EntityManager em;
 @Override @Transactional public CompanySettingsEntity save(CompanySettingsEntity e){if(e.getId()==null){em.persist(e);return e;}return em.merge(e);}
 @Override public CompanySettingsEntity findById(Long id){return id==null?null:em.find(CompanySettingsEntity.class,id);}
 @Override public List<CompanySettingsEntity> findAll(){return em.createNamedQuery("CompanySettingsEntity.findAll",CompanySettingsEntity.class).getResultList();}
 @Override @Transactional public void delete(Long id){CompanySettingsEntity e=findById(id);if(e!=null)em.remove(e);}
}
