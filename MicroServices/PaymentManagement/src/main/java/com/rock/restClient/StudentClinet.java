package com.rock.restClient;

import java.lang.module.ModuleDescriptor.Builder;
import java.util.List;

import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.rock.dto.StudentDetailsDTO;
import com.rock.exception.StudentNotFoundException;
import com.rock.exception.StudentServerNotRespondingException;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Component
public class StudentClinet {

	private final RestClient restClient;
	
//	public  StudentClinet (RestClient.Builder builder) {
//		this.restClient= builder.baseUrl("http://localhost:8080").build();
//	}
	
	public  StudentClinet (RestClient.Builder builder) {
		this.restClient= builder.baseUrl("http://STUDENTMANAGEMENT").build();
	}
	
	@CircuitBreaker(name = "StudentManagement", fallbackMethod = "CheckServerStatus")
	public ResponseEntity<StudentDetailsDTO> getStudentById(Long studentId){
		 
		return restClient.get()
				.uri("/student/{id}", studentId)
				.retrieve()
				.onStatus(status -> status.isSameCodeAs(HttpStatus.NOT_FOUND),
						(req, res) -> {
							throw new StudentNotFoundException("student not foudn wiht this id : "+ studentId);
						})
				.toEntity(StudentDetailsDTO.class);
	}
	
	
	public ResponseEntity<StudentDetailsDTO> CheckServerStatus(Long studentId ,Throwable ex) {
		throw new StudentServerNotRespondingException("Student server is down, please try after some time");
		
	}
	
	
	public ResponseEntity<List<StudentDetailsDTO>> getAllStudents(){
		
		 return restClient.get()
				.uri("/student")
				.retrieve()
				.toEntity(new ParameterizedTypeReference<List<StudentDetailsDTO>>() {});
		 
	}

	
	
}
