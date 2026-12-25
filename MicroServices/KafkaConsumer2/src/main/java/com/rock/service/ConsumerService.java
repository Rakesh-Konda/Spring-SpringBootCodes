package com.rock.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.rock.Student;

@Service
public class ConsumerService {

	@KafkaListener(topics = "mypayments", groupId = "Payemts-Group")
	public void consumeMessage(String message) {
		System.out.println(message);
	}
	
	@KafkaListener(topics = "students", groupId = "Students-Group", 
			containerFactory = "studentKafkaListenerContainerFactory")
	public void consumeStudent(Student student) {
		System.out.println(student);
	}
	
}
