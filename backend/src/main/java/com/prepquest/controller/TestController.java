package com.prepquest.controller;

import com.prepquest.entity.User;
import com.prepquest.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3001", "http://localhost:5173"})
public class TestController {
    
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    @PostMapping("/create-user")
    public ResponseEntity<String> testCreateUser() {
        try {
            User user = new User();
            user.setUsername("testuser123");
            user.setEmail("test123@example.com");
            user.setPassword(passwordEncoder.encode("password123"));
            user.setRole(User.Role.USER);
            
            System.out.println("Creating test user with role: " + user.getRole());
            
            User saved = userRepository.save(user);
            return ResponseEntity.ok("User created with ID: " + saved.getId());
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }
}
