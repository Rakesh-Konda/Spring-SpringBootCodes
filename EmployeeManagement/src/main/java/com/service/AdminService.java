package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.controller.AdminController;
import com.dao.AdminDao;
import com.model.Admin;

@Service
public class AdminService {
	
	@Autowired
	AdminDao adminDao;

	@Transactional
	public String SignupAd(String username, String password) {
		
		Admin admin = new Admin(username, password);
		
		return adminDao.singupAdmin(admin);
		
	}

	@Transactional
	public Admin ValidateAdminDeatils(String username, String password) {
	
		Admin admin= new Admin(username, password);
		
		Admin details = adminDao.ValidateAdminDetails(admin);
		
		System.out.println(details);
		
		if  (details!=null && details.getPassword().equals(password)) {
			return details;
		}
		return null;
	}
	
}
