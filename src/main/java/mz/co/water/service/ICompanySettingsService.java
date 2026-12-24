package mz.co.water.service;

import mz.co.water.entity.*;
import java.util.List;

public interface ICompanySettingsService
{
	CompanySettingsEntity save(CompanySettingsEntity e);
	List<CompanySettingsEntity> findAll();
	CompanySettingsEntity findById(Long id);
	void delete(Long id);
}
