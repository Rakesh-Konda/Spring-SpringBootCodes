package com.rock.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProducerController {

	@Autowired
	KafkaTemplate<String, String> kafkaTemplate;
	
	@GetMapping("/send/{msg}")
	public String  produceMessage(@PathVariable String msg) {
		kafkaTemplate.send("mypayments", msg);
		return "Data sent to Kafak Consumer";
		
	}
	
}
