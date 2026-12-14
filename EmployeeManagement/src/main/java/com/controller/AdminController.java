package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.model.Admin;
import com.service.AdminService;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class AdminController {
	
	@Autowired
	AdminService adminService;
	
	@PostMapping("/login")
	public String login(HttpServletRequest request) {
		
		String username=request.getParameter("username");
		String password =request.getParameter("password");
		
		System.out.println(username);
		System.out.println(password);
		
		Admin admin = adminService.ValidateAdminDeatils(username,password);
		
		if(admin!=null) {
			return "redirect:/ftp/employees";
		}else {
			return "redirect:/";
		}
		
		
	}

	
	@GetMapping("/signup")
	public String Signup() {
		return "singUp";
	}
	
	@GetMapping("/login")
	public String login() {
		return "webapp/index.jsp";
	}
	
	@PostMapping("/singup")
	public String SignupAdmin(HttpServletRequest request) {
		
		String username=request.getParameter("username");
		String password =request.getParameter("password");
		
		adminService.SignupAd(username, password);
		
		return "redirect:/";
		
	}
	
}
	
