package com.example.history_quiz_backend.quiz.response;

import com.example.history_quiz_backend.quiz.dto.QuizPerson;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor

public class QuizCreateResponse {
    private boolean success;
    private String message;
    private QuizPerson person;
}
