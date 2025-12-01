package com.example.spring_restapi_project.exceptions;

import java.util.ArrayList;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.spring_restapi_project.response.ErrorResponse;

//@RestControllerAdvice allows us to handle exception for all controllers
@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ErrorResponse handleValidation(MethodArgumentNotValidException ex) {
		// extract message like "name is required" etc.

		// way1
//	   List<String> details=ex.getBindingResult()
//			   .getFieldErrors().stream()
//			   .map(err->err.getField()+" : "+err.getDefaultMessage()).toList();
//	   return new ErrorResponse("Validation Field", details);

		// way2
		List<String> details = new ArrayList<>();
		details.add("Error has come");
		return new ErrorResponse("Validation Field", details);
	}
}
