package com.example.history_quiz_backend.quiz.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class QuizPerson {
    private String nameKr;
    private String nameHanja;
    private String courtesyName;
    private String penName;
    private int birthYear;
    private int deathYear;
    private String activePeriod;
    private String era;
    private String clan;
    private String region;
    private String highestPosition;
    private String position;
    private String socialStatus;
    private String careerPath;
    private String achievements;
    private String politicalFaction;
    private String ideology;
    private String examReference;
}
