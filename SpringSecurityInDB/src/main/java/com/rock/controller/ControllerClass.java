package com.rock.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.rock.dto.PersonRequestDTO;
import com.rock.dto.PersonResponseDTO;
import com.rock.service.ServiceClass;

@RestController
public class ControllerClass {
	
	@Autowired
	ServiceClass serviceClass;
	
	@PostMapping("/signup")
	public PersonResponseDTO singup(@RequestBody PersonRequestDTO personRequestDTO) {
	
		return serviceClass.singup(personRequestDTO);
		
		//return "Called";
	}
	
	@GetMapping("/hi")
	public String hi() {
		return "hu";
	}

}
