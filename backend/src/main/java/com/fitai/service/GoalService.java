package com.fitai.service;

import com.fitai.model.Goal;
import com.fitai.model.User;
import com.fitai.repository.GoalRepository;
import com.fitai.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GoalService {
    
    @Autowired
    private GoalRepository goalRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public Goal createGoal(Long userId, Goal goal) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        goal.setUser(user);
        return goalRepository.save(goal);
    }
    
    public List<Goal> getUserGoals(Long userId) {
        return goalRepository.findByUserIdOrderByDeadlineAsc(userId);
    }
    
    public List<Goal> getActiveGoals(Long userId) {
        return goalRepository.findByUserIdAndStatus(userId, "ACTIVE");
    }
    
    public Optional<Goal> getGoalById(Long id) {
        return goalRepository.findById(id);
    }
    
    public Goal updateGoal(Long id, Goal goalDetails) {
        Goal goal = goalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Goal not found"));
        goal.setGoalType(goalDetails.getGoalType());
        goal.setTargetValue(goalDetails.getTargetValue());
        goal.setDeadline(goalDetails.getDeadline());
        goal.setProgress(goalDetails.getProgress());
        goal.setStatus(goalDetails.getStatus());
        return goalRepository.save(goal);
    }
    
    public void deleteGoal(Long id) {
        goalRepository.deleteById(id);
    }
}
