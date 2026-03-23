package com.prepquest.repository;

import com.prepquest.entity.CodingQuestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CodingQuestionRepository extends JpaRepository<CodingQuestion, Long> {
    
    List<CodingQuestion> findByTopic(String topic);
    
    List<CodingQuestion> findByDifficulty(CodingQuestion.Difficulty difficulty);
    
    List<CodingQuestion> findByTopicAndDifficulty(String topic, CodingQuestion.Difficulty difficulty);
    
    List<CodingQuestion> findByCompanyTag(String companyTag);
    
    @Query("SELECT q FROM CodingQuestion q WHERE LOWER(q.title) LIKE LOWER(CONCAT('%', :title, '%'))")
    List<CodingQuestion> searchByTitle(@Param("title") String title);
    
    @Query("SELECT DISTINCT q.topic FROM CodingQuestion q")
    List<String> findAllTopics();
    
    @Query("SELECT DISTINCT q.companyTag FROM CodingQuestion q")
    List<String> findAllCompanyTags();
    
    @Query("SELECT q FROM CodingQuestion q ORDER BY q.createdAt DESC")
    List<CodingQuestion> findAllOrderByNewest();
}
