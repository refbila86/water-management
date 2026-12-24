package mz.co.water.service;

import mz.co.water.entity.*;
import java.util.List;

public interface IWaterConnectionService
{
	WaterConnectionEntity save(WaterConnectionEntity e);
	List<WaterConnectionEntity> findAll();
	WaterConnectionEntity findById(Long id);
	void delete(Long id);
	List<WaterConnectionEntity> findByCustomer(Long id);
}
