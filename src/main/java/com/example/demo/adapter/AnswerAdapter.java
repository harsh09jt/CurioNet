package com.example.demo.adapter;

import com.example.demo.dtos.AnswerResponseDTO;
import com.example.demo.models.Answer;

public class AnswerAdapter {
	public static AnswerResponseDTO toAnswerResponseDTO(Answer answer){
        return AnswerResponseDTO.builder()
        		.id(answer.getId())
        		.content(answer.getContest())
        		.createdAt(answer.getCreatedAt())
        		.updatedAt(answer.getUpdatedAt())
        		.build() ; 
    }
}
