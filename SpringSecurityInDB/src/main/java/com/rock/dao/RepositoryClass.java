package com.rock.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Repository;

import com.rock.model.Person;


@Repository
public interface RepositoryClass extends JpaRepository<Person, Long> {
	

	public Person findByusername(String name);

}
