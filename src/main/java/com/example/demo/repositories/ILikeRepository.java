package com.example.demo.repositories;

import org.springframework.data.mongodb.repository.ReactiveMongoRepository;

import com.example.demo.models.Like;

public interface ILikeRepository extends ReactiveMongoRepository<Like, String> {

}
