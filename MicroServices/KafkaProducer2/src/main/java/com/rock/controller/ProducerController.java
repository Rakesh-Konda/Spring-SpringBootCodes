package com.rock.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.rock.Student;

@RestController
public class ProducerController {

//	@Qualifier("stringKafkaTemplate")
//	@Autowired
//	private  KafkaTemplate<String, String> kafkaStringTemplate;
//	
//	@Qualifier("studentKafkaTemplate")
//	@Autowired
//	private  KafkaTemplate<String, Student> kafkaStudentTemplate;
	
	private  KafkaTemplate<String, String> kafkaStringTemplate;
	private  KafkaTemplate<String, Student> kafkaStudentTemplate;
	
	
	public ProducerController(@Qualifier("stringKafkaTemplate") KafkaTemplate<String, String> kafkaStringTemplate,
			@Qualifier("studentKafkaTemplate") KafkaTemplate<String, Student> kafkaStudentTemplate) {
		super();
		this.kafkaStringTemplate = kafkaStringTemplate;
		this.kafkaStudentTemplate = kafkaStudentTemplate;
	}

	
	
	@GetMapping("/send/{msg}")
	public String  produceMessage(@PathVariable String msg) {
		kafkaStringTemplate.send("mypayments", msg);
		return "Data sent to Kafak Consumer";
		
	}
	
	@PostMapping("/add")
	public Student addStudent (@RequestBody Student student) {
		kafkaStudentTemplate.send("students", student);
		return student;
		
	}
	
}
