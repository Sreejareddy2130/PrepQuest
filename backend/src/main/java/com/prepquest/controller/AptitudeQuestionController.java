package com.prepquest.controller;

import com.prepquest.dto.AptitudeQuestionDTO;
import com.prepquest.entity.User;
import com.prepquest.service.AptitudeQuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/aptitude")
@CrossOrigin(origins = {"http://localhost:3001", "http://localhost:3000"}, allowCredentials = "true")
public class AptitudeQuestionController {
    
    @Autowired
    private AptitudeQuestionService service;
    
    @GetMapping
    public ResponseEntity<List<AptitudeQuestionDTO>> getAllQuestions() {
        return ResponseEntity.ok(service.getAllQuestions());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<AptitudeQuestionDTO> getQuestion(@PathVariable Long id) {
        return ResponseEntity.ok(service.getQuestion(id));
    }
    
    @GetMapping("/category/{category}")
    public ResponseEntity<List<AptitudeQuestionDTO>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(service.getByCategory(category));
    }
    
    @GetMapping("/difficulty/{difficulty}")
    public ResponseEntity<List<AptitudeQuestionDTO>> getByDifficulty(@PathVariable String difficulty) {
        return ResponseEntity.ok(service.getByDifficulty(difficulty));
    }
    
    @GetMapping("/filter")
    public ResponseEntity<List<AptitudeQuestionDTO>> filterQuestions(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String difficulty) {
        if (category != null && difficulty != null) {
            return ResponseEntity.ok(service.getByCategoryAndDifficulty(category, difficulty));
        }
        return ResponseEntity.ok(service.getAllQuestions());
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<AptitudeQuestionDTO>> searchQuestions(@RequestParam String title) {
        return ResponseEntity.ok(service.searchQuestions(title));
    }
    
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AptitudeQuestionDTO> createQuestion(
            @RequestBody AptitudeQuestionDTO dto,
            @AuthenticationPrincipal User user) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(service.createQuestion(dto, user.getId()));
    }
    
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AptitudeQuestionDTO> updateQuestion(
            @PathVariable Long id,
            @RequestBody AptitudeQuestionDTO dto) {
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
