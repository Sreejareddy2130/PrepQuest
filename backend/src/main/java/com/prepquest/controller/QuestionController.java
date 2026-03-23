package com.prepquest.controller;

import com.prepquest.dto.AnswerRequest;
import com.prepquest.dto.QuestionDTO;
import com.prepquest.entity.User;
import com.prepquest.entity.UserAnswer;
import com.prepquest.service.QuestionService;
import com.prepquest.service.UserAnswerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3001", "http://localhost:3000"}, allowCredentials = "true")
public class QuestionController {
    
    private final QuestionService questionService;
    private final UserAnswerService userAnswerService;
    
    @GetMapping
    public ResponseEntity<List<QuestionDTO>> getAllQuestions() {
        return ResponseEntity.ok(questionService.getAllQuestions());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<QuestionDTO> getQuestionById(@PathVariable Long id) {
        return ResponseEntity.ok(questionService.getQuestionById(id));
    }
    
    @GetMapping("/type/{type}")
    public ResponseEntity<List<QuestionDTO>> getQuestionsByType(@PathVariable String type) {
        com.prepquest.entity.Question.QuestionType questionType = 
            com.prepquest.entity.Question.QuestionType.valueOf(type.toUpperCase());
        return ResponseEntity.ok(questionService.getQuestionsByType(questionType));
    }
    
    @PostMapping("/{id}/answer")
    public ResponseEntity<UserAnswer> submitAnswer(
            @PathVariable Long id,
            @RequestBody AnswerRequest answerRequest,
            @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(userAnswerService.submitAnswer(user.getId(), id, answerRequest));
    }
}
