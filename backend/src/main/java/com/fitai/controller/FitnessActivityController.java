package com.fitai.controller;

import com.fitai.model.FitnessActivity;
import com.fitai.service.FitnessActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/fitness")
@CrossOrigin(origins = "http://localhost:3000")
public class FitnessActivityController {
    
    @Autowired
    private FitnessActivityService fitnessActivityService;
    
    @PostMapping("/activities")
    public ResponseEntity<FitnessActivity> logActivity(@RequestBody FitnessActivity activity,
                                                       @RequestParam Long userId) {
        try {
            FitnessActivity logged = fitnessActivityService.logActivity(userId, activity);
            return ResponseEntity.status(HttpStatus.CREATED).body(logged);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    @GetMapping("/activities")
    public ResponseEntity<List<FitnessActivity>> getUserActivities(@RequestParam Long userId) {
        List<FitnessActivity> activities = fitnessActivityService.getUserActivities(userId);
        return ResponseEntity.ok(activities);
    }
    
    @GetMapping("/activities/{id}")
    public ResponseEntity<FitnessActivity> getActivityById(@PathVariable Long id) {
        Optional<FitnessActivity> activity = fitnessActivityService.getActivityById(id);
        return activity.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND).build());
    }
    
    @DeleteMapping("/activities/{id}")
    public ResponseEntity<Void> deleteActivity(@PathVariable Long id) {
        fitnessActivityService.deleteActivity(id);
        return ResponseEntity.noContent().build();
    }
}
