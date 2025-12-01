package com.example.spring_restapi_project.response;

import java.util.List;

public class ErrorResponse {
	
	private final String message; //higher level error
	private final List<String> errors; //specific field message
	
	public ErrorResponse(String message, List<String> errors) {
		super();
		this.message = message;
		this.errors = errors;
	}
 
	public String getMessage() {
		return message;
	}
 
	public List<String> getErrors() {
		return errors;
	}
}
