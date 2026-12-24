package mz.co.water.service;

import mz.co.water.entity.*;
import java.util.List;

public interface IUserAccountService
{
	UserAccountEntity save(UserAccountEntity e);
	UserAccountEntity findByUsername(String u);
	List<UserAccountEntity> findAll();
	UserAccountEntity findById(Long id);
	void delete(Long id);
}
