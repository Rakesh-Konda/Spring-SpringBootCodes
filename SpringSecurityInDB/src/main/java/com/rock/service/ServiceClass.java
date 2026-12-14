package com.rock.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.rock.dao.RepositoryClass;
import com.rock.dto.PersonRequestDTO;
import com.rock.dto.PersonResponseDTO;
import com.rock.model.Person;

import tools.jackson.databind.util.BeanUtil;

@Service
public class ServiceClass {
	
	@Autowired
	RepositoryClass repositoryClass;
	
	@Autowired
	PasswordEncoder passwordEncoder;

	public PersonResponseDTO singup(PersonRequestDTO personRequestDTO) {
	
		Person person = new Person();
		
		String descryptPassword = passwordEncoder.encode(personRequestDTO.getPassword());
		
		person.setUsername(personRequestDTO.getUsername());
		person.setPassword(descryptPassword);
	
		Person save = repositoryClass.save(person);
		
		PersonResponseDTO personResponseDTO = new PersonResponseDTO();
		
		personResponseDTO.setId(save.getId());
		personResponseDTO.setUsernamer(save.getUsername());
		personResponseDTO.setPassword(save.getPassword());
		
		
		return personResponseDTO;
	
	}
	
	

}
