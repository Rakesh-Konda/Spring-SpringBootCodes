package com.rock.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.rock.dto.CourseDetailsDTO;
import com.rock.dto.ErrorResponseDTO;


@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(CourseNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleCourseNotFoundException(CourseNotFoundException ex){
		return  buildErrorResponseDTO(ex.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(BatchNameAlreadyExist.class)
	public ResponseEntity<ErrorResponseDTO> handleBatchNameAlreadyExist(BatchNameAlreadyExist ex){
		return buildErrorResponseDTO(ex.getMessage(), HttpStatus.CONFLICT);
	}
	
	@ExceptionHandler(InvalidBatchDatesException.class)
	public ResponseEntity<ErrorResponseDTO> handelInvalidBatchDatesException(InvalidBatchDatesException ex){
		return buildErrorResponseDTO(ex.getMessage(), HttpStatus.NOT_ACCEPTABLE);
	}
	
	
	@ExceptionHandler(BatchNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handelBatchNotFoundException(BatchNotFoundException ex){
		return buildErrorResponseDTO(ex.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(InvalidBatchRequestException.class)
	public ResponseEntity<ErrorResponseDTO> handleInvalidBatchRequestException(InvalidBatchRequestException ex){
		return buildErrorResponseDTO(ex.getMessage(), HttpStatus.NOT_FOUND);
	}
	
	public ResponseEntity<ErrorResponseDTO> buildErrorResponseDTO(String message, HttpStatus status){
		
		ErrorResponseDTO errorResponseDTO = new ErrorResponseDTO(message, status.value(),  LocalDateTime.now());
		return new ResponseEntity<ErrorResponseDTO>(errorResponseDTO ,status);
	}
	
	
	
}
