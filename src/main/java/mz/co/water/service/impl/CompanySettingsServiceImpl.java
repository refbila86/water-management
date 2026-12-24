package mz.co.water.service.impl;
import mz.co.water.service.ICompanySettingsService;
import mz.co.water.entity.*; import mz.co.water.repository.ICompanySettingsRepository;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service public class CompanySettingsServiceImpl implements ICompanySettingsService{
 private final ICompanySettingsRepository repository; public CompanySettingsServiceImpl(ICompanySettingsRepository r){repository=r;}
 @Transactional @Override public CompanySettingsEntity save(CompanySettingsEntity e){return repository.save(e);}
 @Transactional(readOnly=true) @Override public List<CompanySettingsEntity> findAll(){return repository.findAll();}
 @Transactional(readOnly=true) @Override public CompanySettingsEntity findById(Long id){return repository.findById(id);}
 @Transactional @Override public void delete(Long id){repository.delete(id);}
}
