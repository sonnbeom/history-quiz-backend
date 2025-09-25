package com.example.history_quiz_backend.quiz.response;
import com.example.history_quiz_backend.quiz.dto.QuizPerson;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor

public class ResponseGuess {
    private boolean success;
    private String message;
    private Data data;

    @Getter
    @Setter
    @NoArgsConstructor
    public static class Data {
        private QuizPerson person;
        private Result result;
    }
    @Getter
    @Setter
    @NoArgsConstructor
    public static class Result {
        private boolean is_answer;
        private double similarity;
    }
}

