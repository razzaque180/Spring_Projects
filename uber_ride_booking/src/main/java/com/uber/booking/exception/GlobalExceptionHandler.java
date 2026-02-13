package com.uber.booking.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
//
//	 @ExceptionHandler(Exception.class)
//	    public ResponseEntity<String> exceptionHandling(Exception ex) {
//	        
//	    	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Some Error Occur!!");
//	    	
//	    }
	
	@ExceptionHandler(ResourceNotFoundExceptionHandler.class)
	public ResponseEntity<String> exceptionHandling(ResourceNotFoundExceptionHandler e) {
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	}
	
	@ExceptionHandler(ResourceAlreadyExistHandler.class)
	public ResponseEntity<String> exceptionHandling(ResourceAlreadyExistHandler e) {
		
		return ResponseEntity.status(HttpStatus.ALREADY_REPORTED).body(e.getMessage());
	}
	
	 
    //handling validation with returning map because it is a best approach
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException e) {

        Map<String, String> errors = new HashMap<>();
      

        e.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }
}
