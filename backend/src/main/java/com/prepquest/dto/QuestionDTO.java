package com.prepquest.dto;

import com.prepquest.entity.Question;
import lombok.Data;

@Data
public class QuestionDTO {
    private Long id;
    private String title;
    private String description;
    private Question.QuestionType type;
    private String correctAnswer;
    private String explanation;
    private int difficulty;
    private String createdByUsername;
}
