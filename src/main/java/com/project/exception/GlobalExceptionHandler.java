package com.project.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(CustomerNotFoundException.class)
	ResponseEntity<String> handleCustomerNotFoundException(CustomerNotFoundException ex) {
		return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleMethodArgumentNotFoundException(MethodArgumentNotValidException e) {
		Map<String, String> errors=new HashMap<>();
		 e.getBindingResult().getFieldErrors().forEach(error-> {
			 errors.put(error.getField(), 
					 error.getDefaultMessage());
	});
		 return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
	}
	
//	@ExceptionHandler(Exception.class)
//	ResponseEntity<String> handleGenericException(Exception exc) {
//		return new ResponseEntity<>("Something went wrong",HttpStatus.INTERNAL_SERVER_ERROR);
//	}
	
	@ExceptionHandler(EmailAlreadyExistsException.class)
	String handleEmailAlreadyExistsException(EmailAlreadyExistsException em) {
		return em.getMessage();
	}
}

