package com.prepquest.repository;

import com.prepquest.entity.UserAnswer;
import com.prepquest.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserAnswerRepository extends JpaRepository<UserAnswer, Long> {
    List<UserAnswer> findByUserId(Long userId);
    
    List<UserAnswer> findByUserIdAndQuestionId(Long userId, Long questionId);
    
    @Query("SELECT ua FROM UserAnswer ua WHERE ua.isCorrect = true")
    List<UserAnswer> findCorrectAnswers();
    
    @Query("SELECT u FROM User u ORDER BY u.totalScore DESC")
    List<User> findTop10ByOrderByScoreDesc();
}
