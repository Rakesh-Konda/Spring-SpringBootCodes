package com.rock.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.rock.model.Person;

@Repository
public interface RepositoryClass extends JpaRepository<Person, Integer> {

	public Person findByusername(String username);
	
}
