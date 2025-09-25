package com.example.history_quiz_backend.quiz.controller;

import com.example.history_quiz_backend.common.response.CommonResponse;
import com.example.history_quiz_backend.common.response.ErrorResponse;
import com.example.history_quiz_backend.quiz.request.RequestGuess;
import com.example.history_quiz_backend.quiz.response.QuizCreateResponse;
import com.example.history_quiz_backend.quiz.response.ResponseGuess;
import com.example.history_quiz_backend.quiz.service.QuizService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Log4j2
@RestController
@RequiredArgsConstructor
public class QuizController {

    private final QuizService quizService;

    @GetMapping("/test")
    public String test() {
        log.info("로그 테스트!");
        return "테스트 호출 - 퀴즈 컨트롤러";
    }
    
    @PostMapping("/quiz")
    public Object createQuiz(){
        QuizCreateResponse quizCreateResponse = quizService.createQuiz();
        if (!quizCreateResponse.isSuccess()){
            return ErrorResponse.of("fail", HttpStatus.BAD_REQUEST, "Fail Code");
        }
        return CommonResponse.success(quizCreateResponse);
    }
    @PostMapping("quiz/guess")
    public Object guessQuizAnswer(@RequestBody RequestGuess requestGuess){
        ResponseGuess responseGuess = quizService.guessQuizPerson(requestGuess);

        if (!responseGuess.isSuccess()){
            return ErrorResponse.of("fail", HttpStatus.BAD_REQUEST, "Fail Code");
        }
        return CommonResponse.success(responseGuess);
    }
}
