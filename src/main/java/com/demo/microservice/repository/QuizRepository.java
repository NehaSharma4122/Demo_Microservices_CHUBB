package com.demo.microservice.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.demo.microservice.model.Quiz;

public interface QuizRepository extends MongoRepository<Quiz, String>{

}
