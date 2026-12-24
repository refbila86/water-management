package mz.co.water.service;

import mz.co.water.entity.*;
import java.util.List;

public interface ICustomerService
{
	CustomerEntity save(CustomerEntity e);
	List<CustomerEntity> findAll();
	CustomerEntity findById(Long id);
	void delete(Long id);
	Long countActive();
}
