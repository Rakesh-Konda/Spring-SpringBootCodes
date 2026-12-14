package com.rock.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

	@GetMapping("/hi")
	public String hi() {
		return "hi";
	}
	
	@GetMapping("/enrol")
	public String enrol() {
		return "hi you are enrolled";
	}
	
	@PreAuthorize("hasRole('SUPERADMIN')")
	@GetMapping("/revenue")
	public String evenue() {
		return "Your revenue  is ....";
	}
}
