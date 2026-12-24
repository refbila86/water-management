package mz.co.water.repository;

import mz.co.water.entity.MeterEntity;
import java.util.List;

public interface IMeterRepository
{
	MeterEntity save(MeterEntity e);
	MeterEntity findById(Long id);
	List<MeterEntity> findAll();
	void delete(Long id);
}
