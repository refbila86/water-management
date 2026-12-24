package mz.co.water.repository;

import mz.co.water.entity.UserAccountEntity;
import java.util.List;

public interface IUserAccountRepository
{
	UserAccountEntity save(UserAccountEntity e);
	UserAccountEntity findById(Long id);
	List<UserAccountEntity> findAll();
	void delete(Long id);
	UserAccountEntity findByUsername(String u);
}
