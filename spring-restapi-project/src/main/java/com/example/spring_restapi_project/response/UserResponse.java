package com.example.spring_restapi_project.response;

public class UserResponse {
	private final String name;
    private final String email;
    private final int age;
    private final long id;
	public UserResponse(long id,String name, String email, int age) {
		super();
		this.id=id;
		this.name = name;
		this.email = email;
		this.age = age;
	}
	public String getName() {
		return name;
	}
	public String getEmail() {
		return email;
	}
	public int getAge() {
		return age;
	}
	public long getId() {
		return id;
	}
}
