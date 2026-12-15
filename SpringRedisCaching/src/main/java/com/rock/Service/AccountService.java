package com.rock.Service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.rock.dao.AccountReposiroty;
import com.rock.model.Account;

@Service
public class AccountService {

	@Autowired
	AccountReposiroty accountReposiroty;
	
	public Account addAccount(Account account) {
	
		return accountReposiroty.save(account);
	}
	
	@Cacheable(value="accounts", key = "#p0")
	public Account getAccount(long id) {
	
		return accountReposiroty.findById(id).get();
	}

	@CachePut(value = "accounts", key ="#p0")
	public Account updateAccount( long id, Account account) {
		Account account2 = accountReposiroty.findById(id).get();
		
		
		BeanUtils.copyProperties(account, account2);
		
		account2.setId(id);
		accountReposiroty.save(account2);
		
		return account2;
	}

	
	@CacheEvict(value = "accounts", key="#p0")
	public String deleteAccount(long id) {
		
		accountReposiroty.deleteById(id);
		
		return "Deleted";
	}

}
