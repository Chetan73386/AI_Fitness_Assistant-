package com.fitai.service;

import com.fitai.model.HealthMetric;
import com.fitai.model.User;
import com.fitai.repository.HealthMetricRepository;
import com.fitai.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HealthMetricService {
    
    @Autowired
    private HealthMetricRepository healthMetricRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public HealthMetric recordMetric(Long userId, HealthMetric metric) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        metric.setUser(user);
        return healthMetricRepository.save(metric);
    }
    
    public List<HealthMetric> getUserMetrics(Long userId) {
        return healthMetricRepository.findByUserIdOrderByRecordDateDesc(userId);
    }
    
    public Optional<HealthMetric> getMetricById(Long id) {
        return healthMetricRepository.findById(id);
    }
    
    public void deleteMetric(Long id) {
        healthMetricRepository.deleteById(id);
    }
}
