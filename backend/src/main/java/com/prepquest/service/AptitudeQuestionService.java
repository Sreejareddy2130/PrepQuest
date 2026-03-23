package com.prepquest.service;

import com.prepquest.dto.AptitudeQuestionDTO;
import com.prepquest.entity.AptitudeQuestion;
import com.prepquest.entity.User;
import com.prepquest.repository.AptitudeQuestionRepository;
import com.prepquest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@SuppressWarnings("null")
public class AptitudeQuestionService {
    
    @Autowired
    private AptitudeQuestionRepository repository;
    
    @Autowired
    private UserRepository userRepository;
    
    public AptitudeQuestionDTO createQuestion(AptitudeQuestionDTO dto, Long createdById) {
        User creator = userRepository.findById(createdById)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        AptitudeQuestion question = new AptitudeQuestion();
        question.setTitle(dto.getTitle());
        question.setQuestionText(dto.getQuestionText());
        question.setOptionA(dto.getOptionA());
        question.setOptionB(dto.getOptionB());
        question.setOptionC(dto.getOptionC());
        question.setOptionD(dto.getOptionD());
        question.setCorrectAnswer(dto.getCorrectAnswer());
        question.setExplanation(dto.getExplanation());
        question.setCategory(AptitudeQuestion.Category.valueOf(dto.getCategory()));
        question.setDifficulty(AptitudeQuestion.Difficulty.valueOf(dto.getDifficulty()));
        question.setMarks(dto.getMarks());
        question.setCreatedBy(creator);
        
        AptitudeQuestion saved = repository.save(question);
        log.info("Aptitude question created: {}", saved.getId());
        return convertToDTO(saved);
    }
    
    public AptitudeQuestionDTO getQuestion(Long id) {
        AptitudeQuestion question = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Question not found"));
        return convertToDTO(question);
    }
    
    public List<AptitudeQuestionDTO> getAllQuestions() {
        return repository.findAllOrderByNewest().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<AptitudeQuestionDTO> getByCategory(String category) {
        return repository.findByCategory(AptitudeQuestion.Category.valueOf(category))
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<AptitudeQuestionDTO> getByDifficulty(String difficulty) {
        return repository.findByDifficulty(AptitudeQuestion.Difficulty.valueOf(difficulty))
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<AptitudeQuestionDTO> getByCategoryAndDifficulty(String category, String difficulty) {
        return repository.findByCategoryAndDifficulty(
            AptitudeQuestion.Category.valueOf(category),
            AptitudeQuestion.Difficulty.valueOf(difficulty)
        ).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<AptitudeQuestionDTO> searchQuestions(String title) {
        return repository.searchByTitle(title).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public AptitudeQuestionDTO updateQuestion(Long id, AptitudeQuestionDTO dto) {
        AptitudeQuestion question = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Question not found"));
        
        question.setTitle(dto.getTitle());
        question.setQuestionText(dto.getQuestionText());
        question.setOptionA(dto.getOptionA());
        question.setOptionB(dto.getOptionB());
        question.setOptionC(dto.getOptionC());
        question.setOptionD(dto.getOptionD());
        question.setCorrectAnswer(dto.getCorrectAnswer());
        question.setExplanation(dto.getExplanation());
        question.setCategory(AptitudeQuestion.Category.valueOf(dto.getCategory()));
        question.setDifficulty(AptitudeQuestion.Difficulty.valueOf(dto.getDifficulty()));
        question.setMarks(dto.getMarks());
        
        AptitudeQuestion updated = repository.save(question);
        log.info("Aptitude question updated: {}", updated.getId());
        return convertToDTO(updated);
    }
    
    public void deleteQuestion(Long id) {
        repository.deleteById(id);
        log.info("Aptitude question deleted: {}", id);
    }
    
    public int getTotalQuestions() {
        return (int) repository.count();
    }
    
    private AptitudeQuestionDTO convertToDTO(AptitudeQuestion question) {
        AptitudeQuestionDTO dto = new AptitudeQuestionDTO();
        dto.setId(question.getId());
        dto.setTitle(question.getTitle());
        dto.setQuestionText(question.getQuestionText());
        dto.setOptionA(question.getOptionA());
        dto.setOptionB(question.getOptionB());
        dto.setOptionC(question.getOptionC());
        dto.setOptionD(question.getOptionD());
        dto.setCorrectAnswer(question.getCorrectAnswer());
        dto.setExplanation(question.getExplanation());
        dto.setCategory(question.getCategory().name());
        dto.setDifficulty(question.getDifficulty().name());
        dto.setMarks(question.getMarks());
        dto.setAttemptsCount(question.getAttemptsCount());
        dto.setCorrectCount(question.getCorrectCount());
        dto.setCreatedAt(question.getCreatedAt());
        dto.setCreatedBy(question.getCreatedBy().getUsername());
        return dto;
    }
}
