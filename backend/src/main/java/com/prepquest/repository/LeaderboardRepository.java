package com.prepquest.repository;

import com.prepquest.entity.Leaderboard;
import com.prepquest.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LeaderboardRepository extends JpaRepository<Leaderboard, Long> {
    
    Optional<Leaderboard> findByUser(User user);
    
    @Query("SELECT l FROM Leaderboard l ORDER BY l.totalScore DESC")
    List<Leaderboard> findAllOrderedByScore();
    
    @Query("SELECT l FROM Leaderboard l ORDER BY l.rank ASC")
    List<Leaderboard> findAllOrderedByRank();
    
    @Query("SELECT l FROM Leaderboard l WHERE l.user.id = :userId")
    Optional<Leaderboard> findByUserId(@Param("userId") Long userId);
    
    @Query(value = "SELECT * FROM leaderboard ORDER BY total_score DESC LIMIT 10", nativeQuery = true)
    List<Leaderboard> findTop10ByScore();
    
    @Query("SELECT COUNT(l) + 1 FROM Leaderboard l WHERE l.totalScore > :score")
    int findRankByScore(@Param("score") int score);
}
