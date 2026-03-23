package com.prepquest.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "leaderboard")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Leaderboard {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
    
    @Column(nullable = false)
    private int totalScore = 0;
    
    @Column(nullable = false)
    private int aptitudeScore = 0;
    
    @Column(nullable = false)
    private int codingScore = 0;
    
    @Column(name = "`rank`", nullable = false)
    private int rank = 0;
    
    @Column(nullable = false)
    private int streak = 0;
    
    @Column(nullable = false)
    private int questionsAttempted = 0;
    
    @Column(nullable = false)
    private int questionsSolved = 0;
    
    @Column(nullable = false)
    private double accuracy = 0.0;
    
    @Column(nullable = false)
    private LocalDateTime lastUpdated = LocalDateTime.now();
    
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}
