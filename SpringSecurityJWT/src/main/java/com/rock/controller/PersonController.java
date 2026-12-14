package com.rock.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.rock.model.Person;
import com.rock.service.PersonService;

@RestController
public class PersonController {
	
	@Autowired
	PersonService personService;

	@PostMapping("/signup")
	public Person signup(@RequestBody Person person) {
		return personService.signup(person);
		
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody Person person) {
		String token = personService.login(person);
		if (token!=null) {
			return ResponseEntity.ok(token);
		}else {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credentials are not correct");
		}
	}
	
}
