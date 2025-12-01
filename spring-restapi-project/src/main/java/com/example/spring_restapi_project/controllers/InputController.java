package com.example.spring_restapi_project.controllers;
import java.util.Objects;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_restapi_project.response.GreetResponse;

@RestController
public class InputController {
	
	//URL Pattern contains a variable segment {name}
	//@PathVariable binds that segment to the 
     @GetMapping("/api/greet/{name}")
     public GreetResponse greetByPath(@PathVariable("name") String name) {
    	 String message="Hello"+name+"!";
    	 return new GreetResponse(name, "en", message);
     }
     
     
     @GetMapping("/api/greet/{name}/{location}")
     public GreetResponse greetByPath(@PathVariable("name") String name,@PathVariable("location") String location) {
    	 String message="Hello "+name+" ,location "+location+"!";
    	 return new GreetResponse(name, "en", message);
     }
     
     @GetMapping("/api/greet")
     public GreetResponse greetByQuery(@RequestParam("name") String name,@RequestParam(name="lang",defaultValue="en")String lang) {
    	 //Choose greeting based on lang
    	 String message=switch(lang.toLowerCase()) {
    	 case "hi"->"Namaste," +name+"!";//http://localhost:8092/api/greet?name=Tushar&lang=hi
    	 case "es" ->"Hola," +name+"!";//http://localhost:8092/api/greet?name=Tushar&lang=es
    	 default -> "Hello" +name+"!";//http://localhost:8092/api/greet?name=Tushar
    	 };
    	 return new GreetResponse(name,"en",message);
     }
     
     //Sometimes a param is optional and we want to handle the null ourselves-- required=false
     @GetMapping("/api/greet/maybe")
     public GreetResponse greetOptional(@RequestParam(name="name",required=false)
     String name) {
    	 //Decide a fallback if client does not provide the param
    	 String safeName=Objects.requireNonNullElse(name, "Guest");//http://localhost:8092/api/greet/maybe?
    	 String message ="Welcome, "+safeName+"!";
    	 return new GreetResponse(safeName,"en",message);
     }
     
     
}
