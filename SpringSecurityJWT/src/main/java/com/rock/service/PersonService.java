package com.rock.service;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.rock.dao.RepositoryClass;
import com.rock.model.Person;
import com.rock.security.JWTService;
import com.rock.security.JwtAuthFilter;

@Service
public class PersonService {

	@Autowired
	RepositoryClass repositoryClass;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	JWTService jwtService;
	
	public Person signup(Person person) {
		
	String encodePassword = passwordEncoder.encode(person.getPassword());
	
		person.setPassword(encodePassword);
		
		return repositoryClass.save(person);
		
	}

	public String login(Person person) {
		
		try {
			authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(person.getUsername(), person.getPassword()));
			return jwtService.generateToken(person.getUsername());
		}catch(Exception  ex) {
			return null;
		}
		
	}

}
