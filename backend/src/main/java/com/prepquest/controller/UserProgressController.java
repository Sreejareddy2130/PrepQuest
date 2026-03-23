package com.prepquest.controller;

import com.prepquest.dto.UserProgressDTO;
import com.prepquest.entity.User;
import com.prepquest.service.UserProgressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/progress")
@CrossOrigin(origins = {"http://localhost:3001", "http://localhost:3000"}, allowCredentials = "true")
public class UserProgressController {
    
    @Autowired
    private UserProgressService service;
    
    @GetMapping("/my")
    public ResponseEntity<UserProgressDTO> getMyProgress(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(service.getUserProgress(user.getId()));
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<UserProgressDTO> getUserProgress(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getUserProgress(userId));
    }
}
