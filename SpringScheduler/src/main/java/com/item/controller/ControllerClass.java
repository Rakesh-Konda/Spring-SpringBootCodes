package com.item.controller;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerClass {

	
//	@Scheduled(cron = "*/4 * * * * *")
//	public void sendMail() {
//		System.out.println("Sending mail......");
//	}
	
	@Scheduled(cron = "0 0 13 * * *")
	public void sendMail() {
		System.out.println("Sending mail......");
	}
	
}
