package mz.co.water.repository;

import mz.co.water.entity.ZoneEntity;
import java.util.List;

public interface IZoneRepository
{
	ZoneEntity save(ZoneEntity e);
	ZoneEntity findById(Long id);
	List<ZoneEntity> findAll();
	void delete(Long id);
	Long countActive();
}
