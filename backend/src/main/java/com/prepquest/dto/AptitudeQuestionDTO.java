package com.prepquest.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AptitudeQuestionDTO {
    
    private Long id;
    private String title;
    private String questionText;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String correctAnswer;
    private String explanation;
    private String category;
    private String difficulty;
    private int marks;
    private int attemptsCount;
    private int correctCount;
    private LocalDateTime createdAt;
    private String createdBy;
}
