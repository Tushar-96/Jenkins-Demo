package com.example.spring_restapi_project.response;

public class GreetResponse {
     private final String name;
     private final String langauge;
     private final String message;
	public String getName() {//getters are required by jackson to serialize fileds into json
		return name;
	}
	public String getLangauge() {
		return langauge;
	}
	public String getMessage() {
		return message;
	}
	public GreetResponse(String name, String langauge, String message) {
		super();
		this.name = name;
		this.langauge = langauge;
		this.message = message;
	}
     
}
