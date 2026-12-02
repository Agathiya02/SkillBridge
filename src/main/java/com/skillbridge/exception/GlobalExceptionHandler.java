package com.skillbridge.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	//Handles Student not found exceptions
	@ExceptionHandler(StudentNotFoundException.class)
	public ResponseEntity<Map<String, String>> handleStudentNotFound(
			StudentNotFoundException ex)
	{
		Map<String, String> response = new HashMap<>();
		response.put("Error", ex.getMessage());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
	}
	
	//Handles Validation errors
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationErrors(
			MethodArgumentNotValidException ex)
	{
		Map<String, String> response = new HashMap<>();
		
		ex.getBindingResult().getFieldErrors().forEach(error -> 
		response.put(error.getField(), error.getDefaultMessage()));
		
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
		
		
	}
	
	@ExceptionHandler(DuplicateStudentEmailException.class)
	public ResponseEntity<Map<String, String>> handleDuplicateEmail(
	        DuplicateStudentEmailException ex) {

	    Map<String, String> response = new HashMap<>();

	    response.put("error", ex.getMessage());

	    return ResponseEntity.status(HttpStatus.CONFLICT)
	            .body(response);
	}
	
	@ExceptionHandler(HttpMessageNotReadableException.class)
	public ResponseEntity<Map<String, String>> handleInvalidJson(
	        HttpMessageNotReadableException ex) {

	    Map<String, String> response = new HashMap<>();

	    response.put("error", "Invalid JSON request");

	    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	            .body(response);
	}
	
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Map<String, String>> handleIllegalArgument(
	        IllegalArgumentException ex) {

	    Map<String, String> response = new HashMap<>();

	    response.put("error", ex.getMessage());

	    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	            .body(response);
	}
	
	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<String> handleDataIntegrityViolation(
	        DataIntegrityViolationException ex) {

	    return new ResponseEntity<>(
	            "Database constraint violation: Duplicate or invalid data",
	            HttpStatus.CONFLICT
	    );
	}
	

}
