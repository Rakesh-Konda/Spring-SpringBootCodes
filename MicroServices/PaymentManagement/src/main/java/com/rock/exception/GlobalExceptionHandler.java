package com.rock.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.rock.dto.ErrorResponseDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(EnrollmentAlreadyExistsException.class)
	public ResponseEntity<ErrorResponseDTO> handleEnrollmentAlreadyExistsException(EnrollmentAlreadyExistsException ex) {
		return buildErroeResponse(ex.getMessage(), HttpStatus.CREATED);
	}

	
	@ExceptionHandler(EnrollmentNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleEnrollmentNotFoundException(EnrollmentNotFoundException ex){
		return buildErroeResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	
	@ExceptionHandler(StudentServerNotRespondingException.class)
	public ResponseEntity<ErrorResponseDTO> handleStudentServerNotRespondingException(StudentServerNotRespondingException ex){
		return buildErroeResponse(ex.getMessage(), HttpStatus.SERVICE_UNAVAILABLE);
	}
	
	@ExceptionHandler(InValidaEnrollmentException.class)
	public ResponseEntity<ErrorResponseDTO> handleInValidaEnrollmentException(InValidaEnrollmentException ex){
		return buildErroeResponse(ex.getMessage(), HttpStatus.NOT_ACCEPTABLE);
	}
	
	@ExceptionHandler(PaymentNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handlePaymentNotFoundException(PaymentNotFoundException ex){
		return buildErroeResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleStudentNotFoundException(StudentNotFoundException ex){
		return buildErroeResponse(ex.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	
	public ResponseEntity<ErrorResponseDTO>  buildErroeResponse(String message, HttpStatus value){
		ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(message, value.value(), LocalDateTime.now());
		return new ResponseEntity<ErrorResponseDTO>(errorResponseDTO, value);
	}
	
}
