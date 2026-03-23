package com.prepquest.service;

import com.prepquest.dto.AnswerRequest;
import com.prepquest.entity.Question;
import com.prepquest.entity.User;
import com.prepquest.entity.UserAnswer;
import com.prepquest.repository.QuestionRepository;
import com.prepquest.repository.UserAnswerRepository;
import com.prepquest.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@SuppressWarnings("null")
public class UserAnswerService {
    
    private final UserAnswerRepository userAnswerRepository;
    private final UserRepository userRepository;
    private final QuestionRepository questionRepository;
    private final UserService userService;
    
    public UserAnswer submitAnswer(Long userId, Long questionId, AnswerRequest answerRequest) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found"));
        
        List<UserAnswer> existingAnswers = userAnswerRepository.findByUserIdAndQuestionId(userId, questionId);
        if (!existingAnswers.isEmpty()) {
            throw new RuntimeException("Answer already submitted for this question");
        }
        
        UserAnswer userAnswer = new UserAnswer();
        userAnswer.setUser(user);
        userAnswer.setQuestion(question);
        userAnswer.setUserAnswer(answerRequest.getAnswer());
        
        boolean isCorrect = answerRequest.getAnswer().trim().equalsIgnoreCase(question.getCorrectAnswer().trim());
        userAnswer.setCorrect(isCorrect);
        
        int points = 0;
        if (isCorrect) {
            points = calculatePoints(question.getDifficulty());
            userService.updateUserScore(userId, points);
        }
        userAnswer.setPoints(points);
        
        return userAnswerRepository.save(userAnswer);
    }
    
    public List<UserAnswer> getUserAnswers(Long userId) {
        return userAnswerRepository.findByUserId(userId);
    }
    
    private int calculatePoints(int difficulty) {
        return switch (difficulty) {
            case 1 -> 10;
            case 2 -> 20;
            case 3 -> 30;
            case 4 -> 40;
            case 5 -> 50;
            default -> 10;
        };
    }
}
