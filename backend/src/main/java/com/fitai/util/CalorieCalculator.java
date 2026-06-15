package com.fitai.util;

public class CalorieCalculator {
    
    // Estimated calories burned per minute for different activities
    private static final double WALKING_CALORIES_PER_MINUTE = 4.0;
    private static final double RUNNING_CALORIES_PER_MINUTE = 10.0;
    private static final double CYCLING_CALORIES_PER_MINUTE = 8.0;
    private static final double GYM_CALORIES_PER_MINUTE = 6.0;
    private static final double YOGA_CALORIES_PER_MINUTE = 3.0;
    
    public static double calculateCalories(String activityType, int duration) {
        double caloriesPerMinute = getCaloriesPerMinute(activityType);
        return caloriesPerMinute * duration;
    }
    
    private static double getCaloriesPerMinute(String activityType) {
        switch (activityType.toLowerCase()) {
            case "walking":
                return WALKING_CALORIES_PER_MINUTE;
            case "running":
                return RUNNING_CALORIES_PER_MINUTE;
            case "cycling":
                return CYCLING_CALORIES_PER_MINUTE;
            case "gym":
                return GYM_CALORIES_PER_MINUTE;
            case "yoga":
                return YOGA_CALORIES_PER_MINUTE;
            default:
                return 5.0; // Default average
        }
    }
}
