package mz.co.water.service;

import mz.co.water.entity.*;
import java.util.List;

public interface IMeterService
{
	MeterEntity save(MeterEntity e);
	List<MeterEntity> findAll();
	MeterEntity findById(Long id);
	void delete(Long id);
}
