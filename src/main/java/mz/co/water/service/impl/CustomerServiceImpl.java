package mz.co.water.service.impl;
import mz.co.water.service.ICustomerService;
import mz.co.water.entity.*; import mz.co.water.repository.ICustomerRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service public class CustomerServiceImpl implements ICustomerService{
 private final ICustomerRepository repository; public CustomerServiceImpl(ICustomerRepository r){repository=r;}
 @Transactional @Override public CustomerEntity save(CustomerEntity e){return repository.save(e);}
 @Transactional(readOnly=true) @Override public List<CustomerEntity> findAll(){return repository.findAll();}
 @Transactional(readOnly=true) @Override public CustomerEntity findById(Long id){return repository.findById(id);}
 @Transactional @Override public void delete(Long id){repository.delete(id);}
 @Transactional(readOnly=true) @Override public Long countActive(){return repository.countActive();}
}
