package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class UserController {
	
	@RequestMapping("/hi")
	
	public String sayhi(Model model) {
		model.addAttribute("name", "Rakesh");
		return "Hi";
	}

	@RequestMapping("/bye")
	@ResponseBody
	public String sayBye() {
		return "Bye.....";
	}
}
