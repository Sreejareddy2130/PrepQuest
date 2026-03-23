package com.prepquest.service;

import com.prepquest.dto.LeaderboardDTO;
import com.prepquest.entity.Leaderboard;
import com.prepquest.entity.User;
import com.prepquest.repository.LeaderboardRepository;
import com.prepquest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class LeaderboardService {
    
    @Autowired
    private LeaderboardRepository repository;
    
    @Autowired
    private UserRepository userRepository;
    
    public LeaderboardDTO createLeaderboardEntry(Long userId) {
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Leaderboard leaderboard = new Leaderboard();
        leaderboard.setUser(user);
        leaderboard.setTotalScore(0);
        leaderboard.setAptitudeScore(0);
        leaderboard.setCodingScore(0);
        leaderboard.setRank(999);
        leaderboard.setStreak(0);
        leaderboard.setQuestionsAttempted(0);
        leaderboard.setQuestionsSolved(0);
        leaderboard.setAccuracy(0.0);
        
        Leaderboard saved = repository.save(leaderboard);
        log.info("Leaderboard entry created for user: {}", userId);
        return convertToDTO(saved);
    }
    
    public LeaderboardDTO getByUserId(Long userId) {
        Leaderboard leaderboard = repository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("Leaderboard entry not found"));
        return convertToDTO(leaderboard);
    }
    
    public List<LeaderboardDTO> getTopLeaderboard(int limit) {
        List<Leaderboard> result = repository.findAllOrderedByScore();
        return result.stream()
            .limit(limit)
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<LeaderboardDTO> getAllLeaderboard() {
        return repository.findAllOrderedByScore().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public void updateScores(Long userId, int aptitudePoints, int codingPoints) {
        Leaderboard leaderboard = repository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("Leaderboard entry not found"));
        
        leaderboard.setAptitudeScore(leaderboard.getAptitudeScore() + aptitudePoints);
        leaderboard.setCodingScore(leaderboard.getCodingScore() + codingPoints);
        leaderboard.setTotalScore(leaderboard.getAptitudeScore() + leaderboard.getCodingScore());
        leaderboard.setLastUpdated(LocalDateTime.now());
        
        int newRank = repository.findRankByScore(leaderboard.getTotalScore());
        leaderboard.setRank(newRank);
        
        repository.save(leaderboard);
        log.info("Leaderboard updated for user: {}", userId);
    }
    
    public void updateQuestionsAttempted(Long userId) {
        Leaderboard leaderboard = repository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("Leaderboard entry not found"));
        
        leaderboard.setQuestionsAttempted(leaderboard.getQuestionsAttempted() + 1);
        repository.save(leaderboard);
    }
    
    public void updateQuestionsSolved(Long userId) {
        Leaderboard leaderboard = repository.findByUserId(userId)
            .orElseThrow(() -> new RuntimeException("Leaderboard entry not found"));
        
        leaderboard.setQuestionsSolved(leaderboard.getQuestionsSolved() + 1);
        
        if (leaderboard.getQuestionsAttempted() > 0) {
            double accuracy = (double) leaderboard.getQuestionsSolved() / leaderboard.getQuestionsAttempted() * 100;
            leaderboard.setAccuracy(Math.round(accuracy * 100.0) / 100.0);
        }
        
        repository.save(leaderboard);
    }
    
    private LeaderboardDTO convertToDTO(Leaderboard leaderboard) {
        LeaderboardDTO dto = new LeaderboardDTO();
        dto.setId(leaderboard.getId());
        dto.setUserId(leaderboard.getUser().getId());
        dto.setUsername(leaderboard.getUser().getUsername());
        dto.setTotalScore(leaderboard.getTotalScore());
        dto.setAptitudeScore(leaderboard.getAptitudeScore());
        dto.setCodingScore(leaderboard.getCodingScore());
        dto.setRank(leaderboard.getRank());
        dto.setStreak(leaderboard.getStreak());
        dto.setQuestionsAttempted(leaderboard.getQuestionsAttempted());
        dto.setQuestionsSolved(leaderboard.getQuestionsSolved());
        dto.setAccuracy(leaderboard.getAccuracy());
        dto.setLastUpdated(leaderboard.getLastUpdated());
        return dto;
    }
}
