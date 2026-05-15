package com.rit.HR.performance_management_system.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<String> handleResourceNotFound(ResourceNotFoundException ex){
		
		return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
	}
	
	

	@ExceptionHandler(Exception.class)
	public ResponseEntity<Map<String, Object>> handleGlobalException(Exception ex){

    ex.printStackTrace();

	    Map<String, Object> error = new HashMap<>();
	    error.put("message", ex.getMessage());
	    error.put("status", HttpStatus.INTERNAL_SERVER_ERROR.value());

	    return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException ex){
			Map<String, String> error = new HashMap<>();
			ex.getBindingResult().getFieldErrors().forEach(errors ->{
				error.put(errors.getField(), errors.getDefaultMessage());
			});
			
			return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
		}
	}


