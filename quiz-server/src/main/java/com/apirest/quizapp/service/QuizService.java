package com.apirest.quizapp.service;

import com.apirest.quizapp.dto.request.AnswerRequest;
import com.apirest.quizapp.dto.request.QuizRequest;
import com.apirest.quizapp.dto.response.CheckAnswerResponse;
import com.apirest.quizapp.dto.response.QuestionResponse;
import com.apirest.quizapp.dto.response.QuizDetailResponse;
import com.apirest.quizapp.dto.response.QuizResponse;
import com.apirest.quizapp.feign.QuizInterface;
import com.apirest.quizapp.handler.exceptions.ResourceNotFoundException;
import com.apirest.quizapp.mapper.QuizMapper;
import com.apirest.quizapp.model.Quiz;
import com.apirest.quizapp.repository.QuizRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class QuizService {

    private final QuizMapper quizMapper;
    private final QuizRepository quizRepository;
    private final QuizInterface quizInterface;

    public void createQuiz(QuizRequest quizRequest) {

        List<Integer> questionIds = quizInterface.getQuestionsForQuiz(
                quizRequest.category(),
                quizRequest.nQuestions()
        ).getBody();


        Quiz quiz = quizMapper.toEntity(quizRequest);

        quiz.setQuestionIds(questionIds);

        quizRepository.save(quiz);

    }

    public List<QuizResponse> getAllQuizzes() {
        List<Quiz> quizzes = quizRepository.findAll();

        return quizMapper.toResponseList(quizzes);
    }

    public QuizDetailResponse getQuizDetails(Integer id) {
        Quiz quiz = quizRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Quiz not found"));

        List<QuestionResponse> questions = getQuizQuestions(quiz.getQuestionIds());
        return quizMapper.toDetailsResponse(quiz, questions);
    }

    public CheckAnswerResponse checkQuizQuestionAnswer(List<AnswerRequest> answers) {
        return quizInterface.checkAnswers(answers).getBody();
    }

    private List<QuestionResponse> getQuizQuestions(List<Integer> questionIds) {
        return quizInterface.getQuestionsById(questionIds).getBody();
    }

}
