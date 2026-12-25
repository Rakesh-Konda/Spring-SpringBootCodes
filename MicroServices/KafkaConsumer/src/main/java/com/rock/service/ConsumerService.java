package com.rock.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class ConsumerService {

	@KafkaListener(topics = "mypayments", groupId = "Payemts-Group")
	public void consumeMessage(String message) {
		System.out.println(message);
	}
	
}
