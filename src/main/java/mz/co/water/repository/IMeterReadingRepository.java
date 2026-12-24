package mz.co.water.repository;

import mz.co.water.entity.MeterReadingEntity;
import java.util.List;

public interface IMeterReadingRepository
{
	MeterReadingEntity save(MeterReadingEntity e);
	MeterReadingEntity findById(Long id);
	List<MeterReadingEntity> findAll();
	void delete(Long id);
	MeterReadingEntity findLastByConnection(Long id);
}
