package com.item.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MailController {
	
	
	@Autowired
	JavaMailSender javaMailSender;
	
	
	
	@PostMapping("/send")
	public String mailSender(@RequestParam String Toemail) {
		
		SimpleMailMessage mail= new SimpleMailMessage();
		
		mail.setTo(Toemail);
		mail.setSubject("Testing Java email sending");
		mail.setText("Hello Guys");
		
		mail.setCc("rakeshkonda341@gmail.com");
		
		javaMailSender.send(mail);
		
		return "Mails sent successfully...";
		
	}

}
