package com.prepquest.controller;

import com.prepquest.dto.CodingQuestionDTO;
import com.prepquest.entity.User;
import com.prepquest.service.CodingQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/coding")
@CrossOrigin(origins = {"http://localhost:3001", "http://localhost:3000"}, allowCredentials = "true")
public class CodingQuestionController {
    
    @Autowired
    private CodingQuestionService service;
    
    @GetMapping
    public ResponseEntity<List<CodingQuestionDTO>> getAllQuestions() {
        return ResponseEntity.ok(service.getAllQuestions());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<CodingQuestionDTO> getQuestion(@PathVariable Long id) {
        return ResponseEntity.ok(service.getQuestion(id));
    }
    
    @GetMapping("/topic/{topic}")
    public ResponseEntity<List<CodingQuestionDTO>> getByTopic(@PathVariable String topic) {
        return ResponseEntity.ok(service.getByTopic(topic));
    }
    
    @GetMapping("/difficulty/{difficulty}")
    public ResponseEntity<List<CodingQuestionDTO>> getByDifficulty(@PathVariable String difficulty) {
        return ResponseEntity.ok(service.getByDifficulty(difficulty));
    }
    
    @GetMapping("/company/{companyTag}")
    public ResponseEntity<List<CodingQuestionDTO>> getByCompanyTag(@PathVariable String companyTag) {
        return ResponseEntity.ok(service.getByCompanyTag(companyTag));
    }
    
    @GetMapping("/filter")
    public ResponseEntity<List<CodingQuestionDTO>> filterQuestions(
            @RequestParam(required = false) String topic,
            @RequestParam(required = false) String difficulty) {
        if (topic != null && difficulty != null) {
            return ResponseEntity.ok(service.getByTopicAndDifficulty(topic, difficulty));
        }
        return ResponseEntity.ok(service.getAllQuestions());
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<CodingQuestionDTO>> searchQuestions(@RequestParam String title) {
        return ResponseEntity.ok(service.searchQuestions(title));
    }
    
    @GetMapping("/topics/all")
    public ResponseEntity<List<String>> getAllTopics() {
        return ResponseEntity.ok(service.getAllTopics());
    }
    
    @GetMapping("/companies/all")
    public ResponseEntity<List<String>> getAllCompanyTags() {
        return ResponseEntity.ok(service.getAllCompanyTags());
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CodingQuestionDTO> createQuestion(
            @RequestBody CodingQuestionDTO dto,
            @AuthenticationPrincipal User user) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.createQuestion(dto, user.getId()));
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CodingQuestionDTO> updateQuestion(
            @PathVariable Long id,
            @RequestBody CodingQuestionDTO dto) {
        return ResponseEntity.ok(service.updateQuestion(id, dto));
    }
    
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {
        service.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/count")
    public ResponseEntity<Integer> getTotalQuestions() {
        return ResponseEntity.ok(service.getTotalQuestions());
    }
}
