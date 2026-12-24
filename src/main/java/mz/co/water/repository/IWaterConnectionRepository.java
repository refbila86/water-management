package mz.co.water.repository;

import mz.co.water.entity.WaterConnectionEntity;
import java.util.List;

public interface IWaterConnectionRepository
{
	WaterConnectionEntity save(WaterConnectionEntity e);
	WaterConnectionEntity findById(Long id);
	List<WaterConnectionEntity> findAll();
	void delete(Long id);
	List<WaterConnectionEntity> findByCustomer(Long id);
	Long countByStatus(mz.co.water.entity.enums.ConnectionStatusEnum s);
}
