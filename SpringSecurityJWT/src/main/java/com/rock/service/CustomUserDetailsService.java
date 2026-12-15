package com.rock.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.rock.dao.RepositoryClass;
import com.rock.model.Authority;
import com.rock.model.Person;

@Service
public class CustomUserDetailsService implements UserDetailsService{

	@Autowired
	RepositoryClass repositoryClass;
	
	
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Person person = repositoryClass.findByusername(username);
		
		List<Authority> authorities = person.getAuthority();
		
		List<GrantedAuthority> grantedAuthorities = new ArrayList<>();
		
		for (Authority authority : authorities) {
			
			String role= authority.getRole();
			SimpleGrantedAuthority simpleGrantedAuthority = new SimpleGrantedAuthority("ROLE_"+role);
			grantedAuthorities.add(simpleGrantedAuthority);
		}
		
		return User.builder()
				.username(person.getUsername())
				.password(person.getPassword())
				.authorities(grantedAuthorities)
				.build();
	
	}

}
