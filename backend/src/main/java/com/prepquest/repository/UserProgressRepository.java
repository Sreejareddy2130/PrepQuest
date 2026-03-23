package com.prepquest.repository;

import com.prepquest.entity.UserProgress;
import com.prepquest.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserProgressRepository extends JpaRepository<UserProgress, Long> {
    
    Optional<UserProgress> findByUser(User user);
    
    Optional<UserProgress> findByUserId(Long userId);
}
