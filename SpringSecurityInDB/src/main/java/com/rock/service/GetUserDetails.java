package com.rock.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.rock.dao.RepositoryClass;
import com.rock.model.Person;

@Service
public class GetUserDetails implements UserDetailsService {
	
// in normal flow request comes to UserDetailsService and execute the laodUserByUsername, but here 
//	users are there in DB, so first we have to Override LoadUserByusername method then get user from 
// DB and validation will happen here	
	
	@Autowired
	RepositoryClass repositoryClass;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		//System.out.println(person.toString());
		
		System.out.println("Entered into......");
		
		Person person = repositoryClass.findByusername(username);
		
		System.out.println(person.toString());
		
		return User.builder()
					.username(person.getUsername())
					.password(person.getPassword())
					.build();
		
	}

}
