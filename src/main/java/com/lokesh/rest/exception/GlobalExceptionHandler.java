package com.lokesh.rest.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException exception)
	{
		Map<String,String> errorMap = new HashMap<>();
		exception.getBindingResult()
	             .getAllErrors()
		         .forEach(error ->{
		        	 String feildName=((FieldError) error).getField();
		        	 String errorMessage=error.getDefaultMessage();
		        	 errorMap.put(feildName, errorMessage);
		         });
		   return ResponseEntity.status(HttpStatus.BAD_REQUEST)
		                        .header("info", "error message")
		                         .body(errorMap);
	}
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<String> handleIllegalArgumentException(IllegalArgumentException ex) {
    return new ResponseEntity<>("Invalid input: " + ex.getMessage(), HttpStatus.BAD_REQUEST);
}

}
