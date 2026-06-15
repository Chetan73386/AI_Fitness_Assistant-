package com.fitai.service;

import com.fitai.model.FitnessActivity;
import com.fitai.model.User;
import com.fitai.repository.FitnessActivityRepository;
import com.fitai.repository.UserRepository;
import com.fitai.util.CalorieCalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FitnessActivityService {
    
    @Autowired
    private FitnessActivityRepository fitnessActivityRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public FitnessActivity logActivity(Long userId, FitnessActivity activity) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        activity.setUser(user);
        
        // Calculate calories if not provided
        if (activity.getCaloriesBurned() == null) {
            activity.setCaloriesBurned(CalorieCalculator.calculateCalories(
                    activity.getActivityType(), activity.getDuration()));
        }
        
        return fitnessActivityRepository.save(activity);
    }
    
    public List<FitnessActivity> getUserActivities(Long userId) {
        return fitnessActivityRepository.findByUserIdOrderByActivityDateDesc(userId);
    }
    
    public Optional<FitnessActivity> getActivityById(Long id) {
        return fitnessActivityRepository.findById(id);
    }
    
    public void deleteActivity(Long id) {
        fitnessActivityRepository.deleteById(id);
    }
}
