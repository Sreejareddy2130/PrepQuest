package com.prepquest.service;

import com.prepquest.dto.QuestionDTO;
import com.prepquest.entity.Question;
import com.prepquest.entity.User;
import com.prepquest.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@SuppressWarnings("null")
public class QuestionService {
    
    private final QuestionRepository questionRepository;
    
    public QuestionDTO createQuestion(QuestionDTO questionDTO, User user) {
        Question question = new Question();
        question.setTitle(questionDTO.getTitle());
        question.setDescription(questionDTO.getDescription());
        question.setType(questionDTO.getType());
        question.setCorrectAnswer(questionDTO.getCorrectAnswer());
        question.setExplanation(questionDTO.getExplanation());
        question.setDifficulty(questionDTO.getDifficulty());
        question.setCreatedBy(user);
        
        Question savedQuestion = questionRepository.save(question);
        return convertToDTO(savedQuestion);
    }
    
    public List<QuestionDTO> getAllQuestions() {
        return questionRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<QuestionDTO> getQuestionsByType(Question.QuestionType type) {
        return questionRepository.findByTypeOrderByDifficulty(type).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public QuestionDTO getQuestionById(Long id) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));
        return convertToDTO(question);
    }
    
    public void deleteQuestion(Long id) {
        if (!questionRepository.existsById(id)) {
            throw new RuntimeException("Question not found");
        }
        questionRepository.deleteById(id);
    }
    
    public QuestionDTO updateQuestion(Long id, QuestionDTO questionDTO) {
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));
        
        question.setTitle(questionDTO.getTitle());
        question.setDescription(questionDTO.getDescription());
        question.setType(questionDTO.getType());
        question.setCorrectAnswer(questionDTO.getCorrectAnswer());
        question.setExplanation(questionDTO.getExplanation());
        question.setDifficulty(questionDTO.getDifficulty());
        
        Question updatedQuestion = questionRepository.save(question);
        return convertToDTO(updatedQuestion);
    }
    
    private QuestionDTO convertToDTO(Question question) {
        QuestionDTO dto = new QuestionDTO();
        dto.setId(question.getId());
        dto.setTitle(question.getTitle());
        dto.setDescription(question.getDescription());
        dto.setType(question.getType());
        dto.setCorrectAnswer(question.getCorrectAnswer());
        dto.setExplanation(question.getExplanation());
        dto.setDifficulty(question.getDifficulty());
        dto.setCreatedByUsername(question.getCreatedBy().getUsername());
        return dto;
    }
}
