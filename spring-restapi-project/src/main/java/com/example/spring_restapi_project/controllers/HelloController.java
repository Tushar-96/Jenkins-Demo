package com.example.spring_restapi_project.controllers;

import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_restapi_project.response.HelloResponse;


@RestController    //it is the combination of @controller and @ResponseBody
public class HelloController {
   private final AtomicInteger counter =new AtomicInteger(0);
   
   @GetMapping("/api/hello")
   public HelloResponse hello() {
	   String msg="Hello from Spring REST!";
	   int visit =counter.incrementAndGet();
	   return new HelloResponse(msg,visit);
   }
}
