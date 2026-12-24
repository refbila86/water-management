package mz.co.water.service.impl;
import mz.co.water.service.IMeterService;
import mz.co.water.entity.*; import mz.co.water.repository.IMeterRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service public class MeterServiceImpl implements IMeterService{
 private final IMeterRepository repository; public MeterServiceImpl(IMeterRepository r){repository=r;}
 @Transactional @Override public MeterEntity save(MeterEntity e){return repository.save(e);}
 @Transactional(readOnly=true) @Override public List<MeterEntity> findAll(){return repository.findAll();}
 @Transactional(readOnly=true) @Override public MeterEntity findById(Long id){return repository.findById(id);}
 @Transactional @Override public void delete(Long id){repository.delete(id);}
}
