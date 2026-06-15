package com.fitai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FitnessActivityDTO {
    private Long id;
    private Long userId;
    private String activityType;
    private Integer duration;
    private Double distance;
    private Double caloriesBurned;
}
