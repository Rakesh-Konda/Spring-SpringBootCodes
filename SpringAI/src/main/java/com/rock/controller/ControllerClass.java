package com.rock.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class ControllerClass {

	@Autowired
	ChatClient chatClient;
	
	//@GetMapping("/ai")
	public String hi(String prompt) {
		
		return chatClient
		.prompt()
		.user(prompt)
		.call()
		.content();
		
		 		
	}
	
	
	@GetMapping("/control")
	@ResponseBody
	public String Response(@RequestParam String prompt) {

	    //System.out.println(prompt);

	    return hi(prompt);
	}
	
	@GetMapping("/hm")
	public String home() {
		return "home";
	}
}
