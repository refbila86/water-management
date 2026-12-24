package mz.co.water.repository;

import mz.co.water.entity.CompanySettingsEntity;
import java.util.List;

public interface ICompanySettingsRepository
{
	CompanySettingsEntity save(CompanySettingsEntity e);
	CompanySettingsEntity findById(Long id);
	List<CompanySettingsEntity> findAll();
	void delete(Long id);
}
