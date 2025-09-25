package com.example.history_quiz_backend.quiz.service;

import com.example.history_quiz_backend.quiz.request.RequestGuess;
import com.example.history_quiz_backend.quiz.response.QuizCreateResponse;
import com.example.history_quiz_backend.quiz.response.ResponseGuess;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class QuizService {

    private final RestTemplate restTemplate = new RestTemplate();

    public QuizCreateResponse createQuiz() {
        String url = "http://localhost:8000/api/quiz/create";
        QuizCreateResponse fastApiResponse =
                restTemplate.postForObject(url, null, QuizCreateResponse.class);

        if (fastApiResponse == null || !fastApiResponse.isSuccess()) {
            return QuizCreateResponse.builder()
                    .message("FAIL")
                    .person(null)
                    .success(false).build();
        }

        return fastApiResponse;
    }

    public ResponseGuess guessQuizPerson(RequestGuess requestGuess) {
        String url = "http://localhost:8000/api/quiz/guess";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<RequestGuess> entity = new HttpEntity<>(requestGuess, headers);

        ResponseEntity<ResponseGuess> response =
                restTemplate.exchange(url, HttpMethod.POST, entity, ResponseGuess.class);

        return response.getBody();
    }
}
