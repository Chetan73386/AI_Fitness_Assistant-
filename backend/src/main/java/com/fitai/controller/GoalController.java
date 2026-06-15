package com.fitai.controller;

import com.fitai.model.Goal;
import com.fitai.service.GoalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/goals")
@CrossOrigin(origins = "http://localhost:3000")
public class GoalController {
    
    @Autowired
    private GoalService goalService;
    
    @PostMapping
    public ResponseEntity<Goal> createGoal(@RequestBody Goal goal,
                                          @RequestParam Long userId) {
        try {
            Goal created = goalService.createGoal(userId, goal);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Goal>> getUserGoals(@RequestParam Long userId) {
        List<Goal> goals = goalService.getUserGoals(userId);
        return ResponseEntity.ok(goals);
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<Goal>> getActiveGoals(@RequestParam Long userId) {
        List<Goal> goals = goalService.getActiveGoals(userId);
        return ResponseEntity.ok(goals);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Goal> getGoalById(@PathVariable Long id) {
        Optional<Goal> goal = goalService.getGoalById(id);
        return goal.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Goal> updateGoal(@PathVariable Long id, @RequestBody Goal goal) {
        try {
            Goal updated = goalService.updateGoal(id, goal);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGoal(@PathVariable Long id) {
        goalService.deleteGoal(id);
        return ResponseEntity.noContent().build();
    }
}
