package com.prepquest.controller;

import com.prepquest.dto.TaskDTO;
import com.prepquest.entity.User;
import com.prepquest.repository.UserRepository;
import com.prepquest.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@CrossOrigin(origins = {"http://localhost:3001", "http://localhost:3000"}, allowCredentials = "true")
public class TaskController {
    private final TaskService taskService;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @PostMapping
    public ResponseEntity<TaskDTO> createTask(@RequestBody TaskDTO taskDTO) {
        User user = getCurrentUser();
        TaskDTO createdTask = taskService.createTask(user.getId().toString(), taskDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }

    @GetMapping
    public ResponseEntity<List<TaskDTO>> getAllTasks() {
        User user = getCurrentUser();
        List<TaskDTO> tasks = taskService.getUserTasks(user.getId().toString());
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/completed")
    public ResponseEntity<List<TaskDTO>> getCompletedTasks() {
        User user = getCurrentUser();
        List<TaskDTO> tasks = taskService.getCompletedTasks(user.getId().toString());
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/pending")
    public ResponseEntity<List<TaskDTO>> getPendingTasks() {
        User user = getCurrentUser();
        List<TaskDTO> tasks = taskService.getPendingTasks(user.getId().toString());
        return ResponseEntity.ok(tasks);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskDTO> updateTask(@PathVariable Long id, @RequestBody TaskDTO taskDTO) {
        TaskDTO updatedTask = taskService.updateTask(id, taskDTO);
        return ResponseEntity.ok(updatedTask);
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<TaskDTO> completeTask(@PathVariable Long id) {
        TaskDTO completedTask = taskService.completeTask(id);
        return ResponseEntity.ok(completedTask);
    }

    @PutMapping("/{id}/incomplete")
    public ResponseEntity<TaskDTO> markIncomplete(@PathVariable Long id) {
        TaskDTO incompleteTask = taskService.markIncomplete(id);
        return ResponseEntity.ok(incompleteTask);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
