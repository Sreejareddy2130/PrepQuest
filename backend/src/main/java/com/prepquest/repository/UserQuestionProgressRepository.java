package com.prepquest.repository;

import com.prepquest.entity.User;
import com.prepquest.entity.UserQuestionProgress;
import com.prepquest.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserQuestionProgressRepository extends JpaRepository<UserQuestionProgress, Long> {
    Optional<UserQuestionProgress> findByUserAndQuestion(User user, Question question);
    List<UserQuestionProgress> findByUserAndSolved(User user, Boolean solved);
    List<UserQuestionProgress> findByUser(User user);
    List<UserQuestionProgress> findByUserAndQuestionType(User user, Question.QuestionType type);
    Long countByUserAndSolvedAndCorrect(User user, Boolean solved, Boolean correct);
}
