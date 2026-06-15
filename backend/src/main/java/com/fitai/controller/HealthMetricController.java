package com.fitai.controller;

import com.fitai.model.HealthMetric;
import com.fitai.service.HealthMetricService;
import com.fitai.util.BMICalculator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/health")
@CrossOrigin(origins = "http://localhost:3000")
public class HealthMetricController {
    
    @Autowired
    private HealthMetricService healthMetricService;
    
    @PostMapping("/metrics")
    public ResponseEntity<HealthMetric> recordMetric(@RequestBody HealthMetric metric,
                                                     @RequestParam Long userId) {
        try {
            HealthMetric recorded = healthMetricService.recordMetric(userId, metric);
            return ResponseEntity.status(HttpStatus.CREATED).body(recorded);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
    }
    
    @GetMapping("/metrics")
    public ResponseEntity<List<HealthMetric>> getUserMetrics(@RequestParam Long userId) {
        List<HealthMetric> metrics = healthMetricService.getUserMetrics(userId);
        return ResponseEntity.ok(metrics);
    }
    
    @PostMapping("/bmi")
    public ResponseEntity<BMIResponse> calculateBMI(@RequestBody BMIRequest request) {
        double bmi = BMICalculator.calculateBMI(request.getWeight(), request.getHeight());
        String category = BMICalculator.getBMICategory(bmi);
        return ResponseEntity.ok(new BMIResponse(bmi, category));
    }
    
    @DeleteMapping("/metrics/{id}")
    public ResponseEntity<Void> deleteMetric(@PathVariable Long id) {
        healthMetricService.deleteMetric(id);
        return ResponseEntity.noContent().build();
    }
}

class BMIRequest {
    private Double weight;
    private Double height;
    
    public Double getWeight() {
        return weight;
    }
    
    public void setWeight(Double weight) {
        this.weight = weight;
    }
    
    public Double getHeight() {
        return height;
    }
    
    public void setHeight(Double height) {
        this.height = height;
    }
}

class BMIResponse {
    private Double bmi;
    private String category;
    
    public BMIResponse(Double bmi, String category) {
        this.bmi = bmi;
        this.category = category;
    }
    
    public Double getBmi() {
        return bmi;
    }
    
    public String getCategory() {
        return category;
    }
}
