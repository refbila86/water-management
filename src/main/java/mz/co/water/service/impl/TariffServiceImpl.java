package mz.co.water.service.impl;
import mz.co.water.service.ITariffService;
import mz.co.water.entity.*; import mz.co.water.repository.ITariffRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service public class TariffServiceImpl implements ITariffService{
 private final ITariffRepository repository; public TariffServiceImpl(ITariffRepository r){repository=r;}
 @Transactional @Override public TariffEntity save(TariffEntity e){return repository.save(e);}
 @Transactional(readOnly=true) @Override public List<TariffEntity> findAll(){return repository.findAll();}
 @Transactional(readOnly=true) @Override public TariffEntity findById(Long id){return repository.findById(id);}
 @Transactional @Override public void delete(Long id){repository.delete(id);}
 @Transactional(readOnly=true) @Override public TariffEntity findActive(){return repository.findActive();}
}
