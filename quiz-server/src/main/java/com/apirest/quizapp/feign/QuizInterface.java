package com.apirest.quizapp.feign;

import com.apirest.quizapp.dto.request.AnswerRequest;
import com.apirest.quizapp.dto.response.CheckAnswerResponse;
import com.apirest.quizapp.dto.response.QuestionResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("QUESTION-MICROSERVICE")
public interface QuizInterface {
    @GetMapping("/question/generate")
    public ResponseEntity<List<Integer>> getQuestionsForQuiz(
            @RequestParam String category,
            @RequestParam Integer nQuestions
    );

    @GetMapping("/question/get")
    public ResponseEntity<List<QuestionResponse>> getQuestionsById(
            @RequestParam List<Integer> ids
    );

    @PostMapping("/question/check")
    public ResponseEntity<CheckAnswerResponse> checkAnswers(
            @RequestBody List<AnswerRequest> answers
    );
}
