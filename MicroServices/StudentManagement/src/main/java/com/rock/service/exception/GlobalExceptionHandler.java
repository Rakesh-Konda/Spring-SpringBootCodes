package com.rock.service.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.rock.dto.ErrorResponseDTO;
import com.rock.dto.StudentDetailsDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

	
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleStudentNotFoundException(StudentNotFoundException ex) {
		return buildErrorResponse(HttpStatus.NOT_FOUND, ex.getMessage());
		
	}
	
	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<ErrorResponseDTO> handleEmailNotFoundException(EmailAlreadyExistsException ex){
		return buildErrorResponse(HttpStatus.CONFLICT, ex.getMessage());
	}
	
	
	public ResponseEntity<ErrorResponseDTO> buildErrorResponse(HttpStatus status, String message) {
		ErrorResponseDTO errorResponseDTO= new ErrorResponseDTO(status.value(), message,  LocalDateTime.now());
		return new ResponseEntity<ErrorResponseDTO>(errorResponseDTO, status);
		
	}
}
