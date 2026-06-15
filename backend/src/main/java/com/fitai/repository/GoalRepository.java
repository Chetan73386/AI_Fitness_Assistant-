package com.fitai.repository;

import com.fitai.model.Goal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GoalRepository extends JpaRepository<Goal, Long> {
    List<Goal> findByUserIdAndStatus(Long userId, String status);
    List<Goal> findByUserIdOrderByDeadlineAsc(Long userId);
}
