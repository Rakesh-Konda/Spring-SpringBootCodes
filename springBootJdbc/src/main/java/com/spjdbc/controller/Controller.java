package com.spjdbc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.spjdbc.model.Employee;

@RestController
public class Controller {
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	
	@GetMapping("/hi")
	public String hi() {
		
		Employee emp = new Employee();
		
		return "hi";
	}
	
	@GetMapping("/save")
	public String saveSomeData() {
		
		jdbcTemplate.update("insert into student values(?,?,?)", 15, "Hyd1" , "hyd");
		
		return "Data saved.";
	}

}
