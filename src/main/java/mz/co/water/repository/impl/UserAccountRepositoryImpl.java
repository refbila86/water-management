package mz.co.water.repository.impl;
import mz.co.water.repository.IUserAccountRepository;
import mz.co.water.entity.UserAccountEntity; import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional; import jakarta.persistence.*; import java.util.List;
@Repository public class UserAccountRepositoryImpl implements IUserAccountRepository{
 @PersistenceContext private EntityManager em;
 @Override @Transactional public UserAccountEntity save(UserAccountEntity e){if(e.getId()==null){em.persist(e);return e;}return em.merge(e);}
 @Override public UserAccountEntity findById(Long id){return id==null?null:em.find(UserAccountEntity.class,id);}
 @Override public List<UserAccountEntity> findAll(){return em.createNamedQuery("UserAccountEntity.findAll",UserAccountEntity.class).getResultList();}
 @Override @Transactional public void delete(Long id){UserAccountEntity e=findById(id);if(e!=null)em.remove(e);}
 @Override public UserAccountEntity findByUsername(String u){List<UserAccountEntity> l=em.createNamedQuery("UserAccountEntity.findByUsername",UserAccountEntity.class).setParameter("username",u).getResultList();return l.isEmpty()?null:l.get(0);}
}
