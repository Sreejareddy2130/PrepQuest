package com.prepquest.service;

import com.prepquest.dto.UserQuestionProgressDTO;
import com.prepquest.entity.Question;
import com.prepquest.entity.User;
import com.prepquest.entity.UserQuestionProgress;
import com.prepquest.repository.QuestionRepository;
import com.prepquest.repository.UserQuestionProgressRepository;
import com.prepquest.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
@SuppressWarnings("null")
public class QuestionProgressService {
    private final UserQuestionProgressRepository progressRepository;
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;

    public UserQuestionProgressDTO startQuestion(Long userId, Long questionId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        UserQuestionProgress progress = progressRepository
                .findByUserAndQuestion(user, question)
                .orElse(UserQuestionProgress.builder()
                        .user(user)
                        .question(question)
                        .attemptCount(0)
                        .build());

        progress.setAttemptCount(progress.getAttemptCount() + 1);
        UserQuestionProgress saved = progressRepository.save(progress);
        return mapToDTO(saved);
    }

    public UserQuestionProgressDTO markQuestionSolved(Long userId, Long questionId, Boolean isCorrect) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));

        UserQuestionProgress progress = progressRepository
                .findByUserAndQuestion(user, question)
                .orElseThrow(() -> new RuntimeException("Question progress not found"));

        progress.setSolved(true);
        progress.setCorrect(isCorrect);
        progress.setSolvedAt(LocalDateTime.now());

        if (isCorrect) {
            user.setTotalScore(user.getTotalScore() + (10 * question.getDifficulty()));
            userRepository.save(user);
        }

        UserQuestionProgress saved = progressRepository.save(progress);
        return mapToDTO(saved);
    }

    public List<UserQuestionProgressDTO> getUserSolvedQuestions(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return progressRepository.findByUserAndSolved(user, true)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<UserQuestionProgressDTO> getUserPendingQuestions(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return progressRepository.findByUserAndSolved(user, false)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<UserQuestionProgressDTO> getUserProgress(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return progressRepository.findByUser(user)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public Long getCorrectAnswersCount(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return progressRepository.countByUserAndSolvedAndCorrect(user, true, true);
    }

    private UserQuestionProgressDTO mapToDTO(UserQuestionProgress progress) {
        return UserQuestionProgressDTO.builder()
                .id(progress.getId())
                .questionId(progress.getQuestion().getId())
                .questionTitle(progress.getQuestion().getTitle())
                .solved(progress.getSolved())
                .attemptCount(progress.getAttemptCount())
                .correct(progress.getCorrect())
                .startedAt(progress.getStartedAt())
                .solvedAt(progress.getSolvedAt())
                .updatedAt(progress.getUpdatedAt())
                .build();
    }
}
