package mz.co.water.service.impl;
import mz.co.water.service.IWaterConnectionService;
import mz.co.water.entity.*; import mz.co.water.repository.IWaterConnectionRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service public class WaterConnectionServiceImpl implements IWaterConnectionService{
 private final IWaterConnectionRepository repository; public WaterConnectionServiceImpl(IWaterConnectionRepository r){repository=r;}
 @Transactional @Override public WaterConnectionEntity save(WaterConnectionEntity e){return repository.save(e);}
 @Transactional(readOnly=true) @Override public List<WaterConnectionEntity> findAll(){return repository.findAll();}
 @Transactional(readOnly=true) @Override public WaterConnectionEntity findById(Long id){return repository.findById(id);}
 @Transactional @Override public void delete(Long id){repository.delete(id);}
 @Transactional(readOnly=true) @Override public List<WaterConnectionEntity> findByCustomer(Long id){return repository.findByCustomer(id);}
}
