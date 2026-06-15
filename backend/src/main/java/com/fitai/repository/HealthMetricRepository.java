package com.fitai.repository;

import com.fitai.model.HealthMetric;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface HealthMetricRepository extends JpaRepository<HealthMetric, Long> {
    List<HealthMetric> findByUserIdOrderByRecordDateDesc(Long userId);
    List<HealthMetric> findByUserIdAndRecordDateBetween(Long userId, LocalDateTime start, LocalDateTime end);
}
