package com.prepquest.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProgressDTO {
    
    private Long id;
    private Long userId;
    private String username;
    private int aptitudeAttempted;
    private int aptitudeSolved;
    private int codingAttempted;
    private int codingSolved;
    private double overallAccuracy;
    private String strongestTopic;
    private String weakestTopic;
    private int currentStreak;
    private int maxStreak;
    private LocalDateTime lastActivityDate;
}
