package com.fitai.repository;

import com.fitai.model.FitnessActivity;
import com.fitai.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface FitnessActivityRepository extends JpaRepository<FitnessActivity, Long> {
    List<FitnessActivity> findByUserIdOrderByActivityDateDesc(Long userId);
    List<FitnessActivity> findByUserIdAndActivityDateBetween(Long userId, LocalDateTime start, LocalDateTime end);
}
