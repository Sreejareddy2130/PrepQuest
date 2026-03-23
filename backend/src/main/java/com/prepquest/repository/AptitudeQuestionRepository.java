package com.prepquest.repository;

import com.prepquest.entity.AptitudeQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AptitudeQuestionRepository extends JpaRepository<AptitudeQuestion, Long> {
    
    List<AptitudeQuestion> findByCategory(AptitudeQuestion.Category category);
    
    List<AptitudeQuestion> findByDifficulty(AptitudeQuestion.Difficulty difficulty);
    
    List<AptitudeQuestion> findByCategoryAndDifficulty(
        AptitudeQuestion.Category category,
        AptitudeQuestion.Difficulty difficulty
    );
    
    @Query("SELECT q FROM AptitudeQuestion q WHERE LOWER(q.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<AptitudeQuestion> searchByTitle(@Param("title") String title);
    
    @Query("SELECT q FROM AptitudeQuestion q ORDER BY q.createdAt DESC")
    List<AptitudeQuestion> findAllOrderByNewest();
}
