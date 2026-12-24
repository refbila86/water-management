package mz.co.water.service;

import mz.co.water.entity.*;
import java.util.List;

public interface IZoneService
{
	ZoneEntity save(ZoneEntity e);
	List<ZoneEntity> findAll();
	ZoneEntity findById(Long id);
	void delete(Long id);
}
