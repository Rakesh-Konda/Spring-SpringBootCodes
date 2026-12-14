package com.item;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.fasterxml.jackson.annotation.JsonCreator.Mode;
import com.item.model.User;

@Controller
public class ControllerClass {
	
//	@GetMapping("/hi")
//	public String hi() {
//		return "hi";
//	}
//	
	@GetMapping("/home")
	public String login(Model model) {
		User user = new User();
		model.addAttribute("user", user);
		return "login";
	}
	
	@PostMapping("/login")
	public String gettingDataFromLogin(@RequestParam String email, @RequestParam String pswd, Model model) {
		
		model.addAttribute("email", email);
		model.addAttribute("pswd", pswd);
		
		return "hi";
		
	}

	
	@PostMapping("/login2")
	public String gettingDataFromLogin2(@ModelAttribute User user, Model model) {
		
		model.addAttribute("email", user.getEmail());
		model.addAttribute("pswd", user.getPswd());
		
		return "hi";
		
	}
	
	@GetMapping("/users")
	public String usersList(Model model) {
		
		 List<User> user = new ArrayList<>();
		
		user.add(new User("A@gamil.com", "404"));
		user.add(new User("B@gamil.com", "405"));
		user.add(new User("B@gamil.com", "406"));
		
		user.add(new User("D@gamil.com", "407"));
		
		model.addAttribute("userList", user);
		
		return "users";
		
	}
}
