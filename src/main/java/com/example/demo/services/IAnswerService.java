package com.example.demo.services;

import com.example.demo.dtos.AnswerRequestDTO;
import com.example.demo.dtos.AnswerResponseDTO;

import reactor.core.publisher.Mono;

public interface IAnswerService {
	Mono<AnswerResponseDTO> createAnswer(AnswerRequestDTO answerRequestDTO);
    Mono<AnswerResponseDTO> getAnswerById(String id);
    Mono<AnswerResponseDTO> updateAnswer(String id, AnswerRequestDTO updatedDTO);
    Mono<Void> deleteAnswer(String id);
}

