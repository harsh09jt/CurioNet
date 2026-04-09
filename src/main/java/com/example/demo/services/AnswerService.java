package com.example.demo.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.adapter.AnswerAdapter;
import com.example.demo.dtos.AnswerRequestDTO;
import com.example.demo.dtos.AnswerResponseDTO;
import com.example.demo.models.Answer;
import com.example.demo.repositories.IAnswerRepository;

import reactor.core.publisher.Mono;
import java.time.LocalDateTime;

@Service
public class AnswerService implements IAnswerService {

    @Autowired
    private IAnswerRepository ansRepo;

    @Override
    public Mono<AnswerResponseDTO> createAnswer(AnswerRequestDTO answerRequestDTO) {
        // Convert request DTO to entity
        Answer answer = Answer.builder()
                .questionId(answerRequestDTO.getQuestionId())
                .contest(answerRequestDTO.getContent())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        // Save entity and convert to response DTO
        return ansRepo.save(answer)
        		.map(AnswerAdapter :: toAnswerResponseDTO)
        		.doOnSuccess(response -> System.out.println("Answer created successfully: " + response))
		        .doOnError(error -> System.out.println("Error creating answer: " + error));
    }

    @Override
    public Mono<AnswerResponseDTO> getAnswerById(String id) {
        return ansRepo.findById(id)
        		.map(AnswerAdapter :: toAnswerResponseDTO)
        		.doOnSuccess(response -> System.out.println("Answer fetched successfully: " + response))
		        .doOnError(error -> System.out.println("Error fetching answer: " + error));
    }

    @Override
    public Mono<Void> deleteAnswer(String id) {
        return ansRepo.deleteById(id);
    }

    @Override
    public Mono<AnswerResponseDTO> updateAnswer(String id, AnswerRequestDTO updatedDTO) {
        return ansRepo.findById(id)
                .flatMap(existing -> {
                    existing.setContest(updatedDTO.getContent());
                    existing.setUpdatedAt(LocalDateTime.now());
                    return ansRepo.save(existing);
                })
                .map(AnswerAdapter :: toAnswerResponseDTO)
        		.doOnSuccess(response -> System.out.println("Updated answer successfully: " + response))
		        .doOnError(error -> System.out.println("Error updating answer: " + error));
    }
}
