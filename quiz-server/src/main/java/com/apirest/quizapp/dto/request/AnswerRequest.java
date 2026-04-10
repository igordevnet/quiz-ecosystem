package com.apirest.quizapp.dto.request;

public record AnswerRequest(
        Integer questionId,
        String option
) {
}
