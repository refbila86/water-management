package mz.co.water.service.impl;
import mz.co.water.service.IZoneService;
import mz.co.water.entity.*; import mz.co.water.repository.IZoneRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service public class ZoneServiceImpl implements IZoneService{
 private final IZoneRepository repository; public ZoneServiceImpl(IZoneRepository r){repository=r;}
 @Transactional @Override public ZoneEntity save(ZoneEntity e){return repository.save(e);}
 @Transactional(readOnly=true) @Override public List<ZoneEntity> findAll(){return repository.findAll();}
 @Transactional(readOnly=true) @Override public ZoneEntity findById(Long id){return repository.findById(id);}
 @Transactional @Override public void delete(Long id){repository.delete(id);}
}
