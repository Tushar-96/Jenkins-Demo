package com.example.spring_restapi_project.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.spring_restapi_project.entities.User;
import com.example.spring_restapi_project.repository.UserRepository;
import com.example.spring_restapi_project.request.CreateUserRequest;
import com.example.spring_restapi_project.response.UserResponse;

import jakarta.validation.Valid;

@RestController
//meaning all handler methods write their return values directly as HTTP response
//bodies(JSON)
public class UserController {
	// No DB Connection right now so simple in memory id sequence to simulate
	// "saved"
	// users
	AtomicInteger sequence = new AtomicInteger(1000);
	@Autowired
	private UserRepository userRepository;

	// PostMapping maps HTTP port requests to this method at /api/users
	// @ResponseStatys(HttpStatus.CREATE) sets http status code 201 for successful
	// creation
	// @RequestBody tells Spring to read the request JSON and convert to
	// CreateUserRequest object
	@PostMapping("/api/users")
	@ResponseStatus(HttpStatus.CREATED)
	public List<UserResponse> createUser(@Valid @RequestBody List<CreateUserRequest> req) {

		List<UserResponse> responses = new ArrayList<>();
		for (CreateUserRequest r : req) {
			User user = userRepository.save(new User(r.getName(), r.getEmail(), r.getAge()));
			responses.add(new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getAge()));
		}
		return responses;

//		List<UserResponse> responses = new ArrayList<>();
//		List<User> savedUsers = new ArrayList<>();
//		User user = null;
//		for (CreateUserRequest r : req) {
//			user = userRepository.save(new User(r.getName(), r.getEmail(), r.getAge()));
//		}
//		savedUsers.add(user);
//		return savedUsers;

//		return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getAge());

//		User user = userRepository.save(new User(req.getName(), req.getEmail(), req.getAge()));
//		return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getAge());

		// if we reach here that mean validation has passed. we can create fake user now
//		long newId=sequence.incrementAndGet();
//		return new UserResponse(newId, req.getName(),req.getEmail(), req.getAge());
	}

}
