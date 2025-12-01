package com.example.spring_restapi_project.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.spring_restapi_project.entities.User;

@Repository
public interface UserRepository extends CrudRepository<User, Integer>{

}
