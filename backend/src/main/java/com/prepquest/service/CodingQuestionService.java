package com.prepquest.service;

import com.prepquest.dto.CodingQuestionDTO;
import com.prepquest.entity.CodingQuestion;
import com.prepquest.entity.User;
import com.prepquest.repository.CodingQuestionRepository;
import com.prepquest.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
@SuppressWarnings("null")
public class CodingQuestionService {
    
    @Autowired
    private CodingQuestionRepository repository;
    
    @Autowired
    private UserRepository userRepository;
    
    public CodingQuestionDTO createQuestion(CodingQuestionDTO dto, Long createdById) {
        User creator = userRepository.findById(createdById)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        CodingQuestion question = new CodingQuestion();
        question.setTitle(dto.getTitle());
        question.setDescription(dto.getDescription());
        question.setInputFormat(dto.getInputFormat());
        question.setOutputFormat(dto.getOutputFormat());
        question.setConstraints(dto.getConstraints());
        question.setSampleInput(dto.getSampleInput());
        question.setSampleOutput(dto.getSampleOutput());
        question.setExplanation(dto.getExplanation());
        question.setDifficulty(CodingQuestion.Difficulty.valueOf(dto.getDifficulty()));
        question.setTopic(dto.getTopic());
        question.setCompanyTag(dto.getCompanyTag());
        question.setStarterCode(dto.getStarterCode());
        question.setMarks(dto.getMarks());
        question.setCreatedBy(creator);
        
        CodingQuestion saved = repository.save(question);
        log.info("Coding question created: {}", saved.getId());
        return convertToDTO(saved);
    }
    
    public CodingQuestionDTO getQuestion(Long id) {
        CodingQuestion question = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Question not found"));
        return convertToDTO(question);
    }
    
    public List<CodingQuestionDTO> getAllQuestions() {
        return repository.findAllOrderByNewest().stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<CodingQuestionDTO> getByTopic(String topic) {
        return repository.findByTopic(topic).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<CodingQuestionDTO> getByDifficulty(String difficulty) {
        return repository.findByDifficulty(CodingQuestion.Difficulty.valueOf(difficulty))
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<CodingQuestionDTO> getByTopicAndDifficulty(String topic, String difficulty) {
        return repository.findByTopicAndDifficulty(topic, CodingQuestion.Difficulty.valueOf(difficulty))
            .stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<CodingQuestionDTO> getByCompanyTag(String companyTag) {
        return repository.findByCompanyTag(companyTag).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<CodingQuestionDTO> searchQuestions(String title) {
        return repository.searchByTitle(title).stream()
            .map(this::convertToDTO)
            .collect(Collectors.toList());
    }
    
    public List<String> getAllTopics() {
        return repository.findAllTopics();
    }
    
    public List<String> getAllCompanyTags() {
        return repository.findAllCompanyTags();
    }
    
    public CodingQuestionDTO updateQuestion(Long id, CodingQuestionDTO dto) {
        CodingQuestion question = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Question not found"));
        
        question.setTitle(dto.getTitle());
        question.setDescription(dto.getDescription());
        question.setInputFormat(dto.getInputFormat());
        question.setOutputFormat(dto.getOutputFormat());
        question.setConstraints(dto.getConstraints());
        question.setSampleInput(dto.getSampleInput());
        question.setSampleOutput(dto.getSampleOutput());
        question.setExplanation(dto.getExplanation());
        question.setDifficulty(CodingQuestion.Difficulty.valueOf(dto.getDifficulty()));
        question.setTopic(dto.getTopic());
        question.setCompanyTag(dto.getCompanyTag());
        question.setStarterCode(dto.getStarterCode());
        question.setMarks(dto.getMarks());
        
        CodingQuestion updated = repository.save(question);
        log.info("Coding question updated: {}", updated.getId());
        return convertToDTO(updated);
    }
    
    public void deleteQuestion(Long id) {
        repository.deleteById(id);
        log.info("Coding question deleted: {}", id);
    }
    
    public int getTotalQuestions() {
        return (int) repository.count();
    }
    
    private CodingQuestionDTO convertToDTO(CodingQuestion question) {
        CodingQuestionDTO dto = new CodingQuestionDTO();
        dto.setId(question.getId());
        dto.setTitle(question.getTitle());
        dto.setDescription(question.getDescription());
        dto.setInputFormat(question.getInputFormat());
        dto.setOutputFormat(question.getOutputFormat());
        dto.setConstraints(question.getConstraints());
        dto.setSampleInput(question.getSampleInput());
        dto.setSampleOutput(question.getSampleOutput());
        dto.setExplanation(question.getExplanation());
        dto.setDifficulty(question.getDifficulty().name());
        dto.setTopic(question.getTopic());
        dto.setCompanyTag(question.getCompanyTag());
        dto.setStarterCode(question.getStarterCode());
        dto.setMarks(question.getMarks());
        dto.setAttemptsCount(question.getAttemptsCount());
        dto.setSolvedCount(question.getSolvedCount());
        dto.setCreatedAt(question.getCreatedAt());
        dto.setCreatedBy(question.getCreatedBy().getUsername());
        return dto;
    }
}
