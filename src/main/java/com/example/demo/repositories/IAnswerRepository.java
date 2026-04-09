package com.example.demo.repositories;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.example.demo.models.Answer;

public interface IAnswerRepository extends ReactiveMongoRepository<Answer, String> {

}
