package com.example.spring_restapi_project.response;



/**
 * Simple POJO (Plain Old Java Object) with fields+getters.Spring user Jackson to convert this object into JSON automatically, because we will return it from a @RestController handler method.
 **/
public class HelloResponse {
    private final String message;
    private final int visitNumber;
    
    /**
     * All-arg constructor initializes both fields.Jackson will use getters to product JSON:{"message":"...","visitNumber":...}
     **/
    //getter required for JSON de-serialization -message
	public String getMessage() {
		return message;
	}
	
	//getter required for JSON de-serialization- visitNumber
	public int getVisitNumber() {
		return visitNumber;
	}
    public HelloResponse(String message,int visitNumber) {
    	//initialize both fields
    	super();
    	this.message=message;
    	this.visitNumber=visitNumber;
    }
}
