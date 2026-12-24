package mz.co.water.repository;

import mz.co.water.entity.TariffEntity;
import java.util.List;

public interface ITariffRepository
{
	TariffEntity save(TariffEntity e);
	TariffEntity findById(Long id);
	List<TariffEntity> findAll();
	void delete(Long id);
	TariffEntity findActive();
}
