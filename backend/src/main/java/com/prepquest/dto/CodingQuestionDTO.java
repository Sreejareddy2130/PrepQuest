package com.prepquest.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CodingQuestionDTO {
    
    private Long id;
    private String title;
    private String description;
    private String inputFormat;
    private String outputFormat;
    private String constraints;
    private String sampleInput;
    private String sampleOutput;
    private String explanation;
    private String difficulty;
    private String topic;
    private String companyTag;
    private String starterCode;
    private int marks;
    private int attemptsCount;
    private int solvedCount;
    private LocalDateTime createdAt;
    private String createdBy;
}
