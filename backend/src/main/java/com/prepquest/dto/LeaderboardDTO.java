package com.prepquest.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LeaderboardDTO {
    
    private Long id;
    private Long userId;
    private String username;
    private int totalScore;
    private int aptitudeScore;
    private int codingScore;
    private int rank;
    private int streak;
    private int questionsAttempted;
    private int questionsSolved;
    private double accuracy;
    private LocalDateTime lastUpdated;
}
