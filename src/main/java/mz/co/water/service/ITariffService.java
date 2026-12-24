package mz.co.water.service;

import mz.co.water.entity.*;
import java.util.List;

public interface ITariffService
{
	TariffEntity save(TariffEntity e);
	List<TariffEntity> findAll();
	TariffEntity findById(Long id);
	void delete(Long id);
	TariffEntity findActive();
}
