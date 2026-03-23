package com.prepquest.controller;

import com.prepquest.dto.LeaderboardDTO;
import com.prepquest.entity.User;
import com.prepquest.service.LeaderboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaderboard")
@CrossOrigin(origins = {"http://localhost:3001", "http://localhost:3000"}, allowCredentials = "true")
public class LeaderboardController {
    
    @Autowired
    private LeaderboardService service;
    
    @GetMapping
    public ResponseEntity<List<LeaderboardDTO>> getAllLeaderboard() {
        return ResponseEntity.ok(service.getAllLeaderboard());
    }
    
    @GetMapping("/top")
    public ResponseEntity<List<LeaderboardDTO>> getTopLeaderboard(
            @RequestParam(defaultValue = "10") int limit) {
        return ResponseEntity.ok(service.getTopLeaderboard(limit));
    }
    
    @GetMapping("/my")
    public ResponseEntity<LeaderboardDTO> getMyLeaderboard(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(service.getByUserId(user.getId()));
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<LeaderboardDTO> getUserLeaderboard(@PathVariable Long userId) {
        return ResponseEntity.ok(service.getByUserId(userId));
    }
}
