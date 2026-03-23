package com.prepquest.repository;

import com.prepquest.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
    List<Question> findByType(Question.QuestionType type);
    
    @Query("SELECT q FROM Question q WHERE q.type = ?1 ORDER BY q.difficulty ASC")
    List<Question> findByTypeOrderByDifficulty(Question.QuestionType type);
    
    @Query("SELECT q FROM Question q ORDER BY q.difficulty ASC")
    List<Question> findAllOrderByDifficulty();
}
