package com.example.spring_restapi_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



//@SpringBootApplication tells spring boot to scan the packages and sub packages for components enable auto-configuration like configure tomcat, json etc.

@SpringBootApplication
public class SpringRestapiProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringRestapiProjectApplication.class, args);
	}

}
