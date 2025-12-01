package com.example.spring_restapi_project.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

//we annotate fields to declare validation rules
//Spring will enforce these when you use @Valid

//we request DTO(data Transfer Object) that represent the 
public class CreateUserRequest {
     //The user's full name must not be null/empty or blank
	@NotBlank(message="name is required")
	private String name;
	
    //Must look like email;null and empty fails unless we add @NotBlank separately
	@Email(message="email must be vaild")
	@NotBlank(message="email is required")
	private String email;
	
	@Min(value=18,message="age must be atleast 18")
	private int age;

	
	//No-arg constructor is required for JSON deserialization
	public CreateUserRequest() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
}
