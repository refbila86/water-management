package mz.co.water.repository;

import mz.co.water.entity.CustomerEntity;
import java.util.List;

public interface ICustomerRepository
{
	CustomerEntity save(CustomerEntity e);
	CustomerEntity findById(Long id);
	List<CustomerEntity> findAll();
	void delete(Long id);
	Long countActive();
	Long maxCustomerNumber();
}
