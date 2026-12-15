package com.rock.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rock.model.Account;

@Repository
public interface AccountReposiroty extends JpaRepository<Account, Long> {

}
