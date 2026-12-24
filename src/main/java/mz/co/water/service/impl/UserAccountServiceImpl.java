package mz.co.water.service.impl;
import mz.co.water.service.IUserAccountService;
import mz.co.water.entity.*; import mz.co.water.repository.IUserAccountRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service public class UserAccountServiceImpl implements IUserAccountService{
 private final IUserAccountRepository repository; private final org.springframework.security.crypto.password.PasswordEncoder encoder; public UserAccountServiceImpl(IUserAccountRepository r,org.springframework.security.crypto.password.PasswordEncoder e){repository=r;encoder=e;}
 @Transactional @Override public UserAccountEntity save(UserAccountEntity e){
  if(e.getId()!=null && (e.getPassword()==null||e.getPassword().isBlank())) e.setPassword(repository.findById(e.getId()).getPassword());
  else if(e.getPassword()!=null && !e.getPassword().startsWith("$2")) e.setPassword(encoder.encode(e.getPassword()));
  return repository.save(e);}
 @Transactional(readOnly=true) @Override public UserAccountEntity findByUsername(String u){return repository.findByUsername(u);}
 @Transactional(readOnly=true) @Override public List<UserAccountEntity> findAll(){return repository.findAll();}
 @Transactional(readOnly=true) @Override public UserAccountEntity findById(Long id){return repository.findById(id);}
 @Transactional @Override public void delete(Long id){repository.delete(id);}
}
