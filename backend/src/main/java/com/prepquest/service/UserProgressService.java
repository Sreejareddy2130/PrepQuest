package com.prepquest.service;

import com.prepquest.dto.UserProgressDTO;
import com.prepquest.entity.UserProgress;
import com.prepquest.entity.User;
import com.prepquest.repository.UserProgressRepository;
import com.prepquest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;

@Service
@Slf4j
@SuppressWarnings("null")
public class UserProgressService {
    
    @Autowired
    private UserProgressRepository repository;
    
    @Autowired
    private UserRepository userRepository;
    
    public UserProgressDTO createUserProgress(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        UserProgress progress = new UserProgress();
        progress.setUser(user);
        progress.setAptitudeAttempted(0);
        progress.setAptitudeSolved(0);
        progress.setCodingAttempted(0);
        progress.setCodingSolved(0);
        progress.setOverallAccuracy(0.0);
        progress.setStrongestTopic("None");
        progress.setWeakestTopic("None");
        progress.setCurrentStreak(0);
        progress.setMaxStreak(0);
        progress.setLastActivityDate(LocalDateTime.now());
        
        UserProgress saved = repository.save(progress);
        log.info("User progress created for user: {}", userId);
        return convertToDTO(saved);
    }
    
    public UserProgressDTO getUserProgress(Long userId) {
        UserProgress progress = repository.findByUserId(userId)
            .orElseGet(() -> createUserProgressEntity(userId));
        return convertToDTO(progress);
    }
    
    public void updateAptitudeProgress(Long userId, boolean solved) {
        UserProgress progress = repository.findByUserId(userId)
            .orElseGet(() -> createUserProgressEntity(userId));
        
        progress.setAptitudeAttempted(progress.getAptitudeAttempted() + 1);
        if (solved) {
            progress.setAptitudeSolved(progress.getAptitudeSolved() + 1);
            progress.setCurrentStreak(progress.getCurrentStreak() + 1);
            if (progress.getCurrentStreak() > progress.getMaxStreak()) {
                progress.setMaxStreak(progress.getCurrentStreak());
            }
        } else {
            progress.setCurrentStreak(0);
        }
        
        updateAccuracy(progress);
        progress.setLastActivityDate(LocalDateTime.now());
        repository.save(progress);
        log.info("Aptitude progress updated for user: {}", userId);
    }
    
    public void updateCodingProgress(Long userId, boolean solved) {
        UserProgress progress = repository.findByUserId(userId)
            .orElseGet(() -> createUserProgressEntity(userId));
        
        progress.setCodingAttempted(progress.getCodingAttempted() + 1);
        if (solved) {
            progress.setCodingSolved(progress.getCodingSolved() + 1);
            progress.setCurrentStreak(progress.getCurrentStreak() + 1);
            if (progress.getCurrentStreak() > progress.getMaxStreak()) {
                progress.setMaxStreak(progress.getCurrentStreak());
            }
        } else {
            progress.setCurrentStreak(0);
        }
        
        updateAccuracy(progress);
        progress.setLastActivityDate(LocalDateTime.now());
        repository.save(progress);
        log.info("Coding progress updated for user: {}", userId);
    }
    
    public void updateTopics(Long userId, String strongestTopic, String weakestTopic) {
        UserProgress progress = repository.findByUserId(userId)
            .orElseGet(() -> createUserProgressEntity(userId));
        
        progress.setStrongestTopic(strongestTopic);
        progress.setWeakestTopic(weakestTopic);
        repository.save(progress);
        log.info("Topics updated for user: {}", userId);
    }
    
    private void updateAccuracy(UserProgress progress) {
        int totalAttempted = progress.getAptitudeAttempted() + progress.getCodingAttempted();
        int totalSolved = progress.getAptitudeSolved() + progress.getCodingSolved();
        
        if (totalAttempted > 0) {
            double accuracy = (double) totalSolved / totalAttempted * 100;
            progress.setOverallAccuracy(Math.round(accuracy * 100.0) / 100.0);
        }
    }
    
    private UserProgress createUserProgressEntity(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        UserProgress progress = new UserProgress();
        progress.setUser(user);
        progress.setAptitudeAttempted(0);
        progress.setAptitudeSolved(0);
        progress.setCodingAttempted(0);
        progress.setCodingSolved(0);
        progress.setOverallAccuracy(0.0);
        progress.setStrongestTopic("None");
        progress.setWeakestTopic("None");
        progress.setCurrentStreak(0);
        progress.setMaxStreak(0);
        progress.setLastActivityDate(LocalDateTime.now());
        
        return repository.save(progress);
    }
    
    private UserProgressDTO convertToDTO(UserProgress progress) {
        UserProgressDTO dto = new UserProgressDTO();
        dto.setId(progress.getId());
        dto.setUserId(progress.getUser().getId());
        dto.setUsername(progress.getUser().getUsername());
        dto.setAptitudeAttempted(progress.getAptitudeAttempted());
        dto.setAptitudeSolved(progress.getAptitudeSolved());
        dto.setCodingAttempted(progress.getCodingAttempted());
        dto.setCodingSolved(progress.getCodingSolved());
        dto.setOverallAccuracy(progress.getOverallAccuracy());
        dto.setStrongestTopic(progress.getStrongestTopic());
        dto.setWeakestTopic(progress.getWeakestTopic());
        dto.setCurrentStreak(progress.getCurrentStreak());
        dto.setMaxStreak(progress.getMaxStreak());
        dto.setLastActivityDate(progress.getLastActivityDate());
        return dto;
    }
}
