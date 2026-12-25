package com.rock.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rock.dto.EnrollmentDetailsDTO;
import com.rock.dto.EnrollmentRequestDTO;
import com.rock.service.EnrollmentServiceImpl;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/enroll")
public class EnrollmentController {
	
	private final EnrollmentServiceImpl enrollmentServiceImpl;
  
	@PostMapping
	public ResponseEntity<EnrollmentDetailsDTO> addEnrollment(@RequestBody EnrollmentRequestDTO enrollmentRequestDTO){
		
		EnrollmentDetailsDTO enrollmentDetailsDTO = enrollmentServiceImpl.addEnrollment(enrollmentRequestDTO);
		return new ResponseEntity<EnrollmentDetailsDTO>(enrollmentDetailsDTO, HttpStatus.CREATED);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<EnrollmentDetailsDTO> getEnrollById(@PathVariable Long id){
		
		EnrollmentDetailsDTO enrollById = enrollmentServiceImpl.getEnrollById(id);
		return new ResponseEntity<EnrollmentDetailsDTO>(enrollById, HttpStatus.OK);
	}
	
	@GetMapping
	public ResponseEntity<List<EnrollmentDetailsDTO>> getAllEnrolls(@RequestParam(required = false) Long id){
		
		List<EnrollmentDetailsDTO> allEnrolls = enrollmentServiceImpl.getAllEnrolls(id);
		return new ResponseEntity<List<EnrollmentDetailsDTO>>(allEnrolls, HttpStatus.OK);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> cancelEnrollment(@PathVariable Long id){
		
		enrollmentServiceImpl.cancelEnrollment(id);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
}
