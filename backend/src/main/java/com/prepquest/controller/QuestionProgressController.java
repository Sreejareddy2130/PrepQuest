package com.prepquest.controller;

import com.prepquest.dto.UserQuestionProgressDTO;
import com.prepquest.entity.User;
import com.prepquest.repository.UserRepository;
import com.prepquest.service.QuestionProgressService;
import lombok.RequiredArgsConstructor;
import lombok.Data;
import lombok.Builder;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/question-progress")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3001", "http://localhost:3000"}, allowCredentials = "true")
public class QuestionProgressController {
    private final QuestionProgressService progressService;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping("/start/{questionId}")
    public ResponseEntity<UserQuestionProgressDTO> startQuestion(@PathVariable Long questionId) {
        User user = getCurrentUser();
        UserQuestionProgressDTO progress = progressService.startQuestion(user.getId(), questionId);
        return ResponseEntity.ok(progress);
    }

    @PostMapping("/solve/{questionId}")
    public ResponseEntity<UserQuestionProgressDTO> markQuestionSolved(
            @PathVariable Long questionId,
            @RequestParam Boolean isCorrect) {
        User user = getCurrentUser();
        UserQuestionProgressDTO progress = progressService.markQuestionSolved(user.getId(), questionId, isCorrect);
        return ResponseEntity.ok(progress);
    }

    @GetMapping("/solved")
    public ResponseEntity<List<UserQuestionProgressDTO>> getSolvedQuestions() {
        User user = getCurrentUser();
        List<UserQuestionProgressDTO> solved = progressService.getUserSolvedQuestions(user.getId());
        return ResponseEntity.ok(solved);
    }

    @GetMapping("/pending")
    public ResponseEntity<List<UserQuestionProgressDTO>> getPendingQuestions() {
        User user = getCurrentUser();
        List<UserQuestionProgressDTO> pending = progressService.getUserPendingQuestions(user.getId());
        return ResponseEntity.ok(pending);
    }

    @GetMapping("/progress")
    public ResponseEntity<List<UserQuestionProgressDTO>> getUserProgress() {
        User user = getCurrentUser();
        List<UserQuestionProgressDTO> progress = progressService.getUserProgress(user.getId());
        return ResponseEntity.ok(progress);
    }

    @GetMapping("/stats")
    public ResponseEntity<StatsDTO> getStats() {
        User user = getCurrentUser();
        Long correctAnswers = progressService.getCorrectAnswersCount(user.getId());
        List<UserQuestionProgressDTO> progress = progressService.getUserProgress(user.getId());
        
        long solvedCount = progress.stream().filter(p -> p.getSolved()).count();
        long totalAttempts = progress.stream().mapToLong(p -> p.getAttemptCount().longValue()).sum();
        
        StatsDTO stats = StatsDTO.builder()
                .totalQuestions((long)progress.size())
                .solvedQuestions(solvedCount)
                .correctAnswers(correctAnswers)
                .totalAttempts(totalAttempts)
                .accuracy(solvedCount > 0 ? (correctAnswers * 100 / solvedCount) : 0)
                .build();
        
        return ResponseEntity.ok(stats);
    }

    @Data
    @Builder
    public static class StatsDTO {
        private Long totalQuestions;
        private Long solvedQuestions;
        private Long correctAnswers;
        private Long totalAttempts;
        private Long accuracy;
    }
}
