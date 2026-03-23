package com.prepquest.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_progress")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserProgress {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;
    
    @Column(nullable = false)
    private int aptitudeAttempted = 0;
    
    @Column(nullable = false)
    private int aptitudeSolved = 0;
    
    @Column(nullable = false)
    private int codingAttempted = 0;
    
    @Column(nullable = false)
    private int codingSolved = 0;
    
    @Column(nullable = false)
    private double overallAccuracy = 0.0;
    
    @Column(nullable = false)
    private String strongestTopic = "None";
    
    @Column(nullable = false)
    private String weakestTopic = "None";
    
    @Column(nullable = false)
    private int currentStreak = 0;
    
    @Column(nullable = false)
    private int maxStreak = 0;
    
    @Column(nullable = false)
    private LocalDateTime lastActivityDate = LocalDateTime.now();
    
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @Column(nullable = false)
    private LocalDateTime updatedAt = LocalDateTime.now();
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
