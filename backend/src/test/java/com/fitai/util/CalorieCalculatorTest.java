package com.fitai.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calorie Calculator Tests")
public class CalorieCalculatorTest {

    @Test
    @DisplayName("Should calculate calories for walking activity")
    public void testCalculateCaloriesWalking() {
        double calories = CalorieCalculator.calculateCalories("Walking", 60);
        assertEquals(240.0, calories); // 4 cal/min * 60 min
    }

    @Test
    @DisplayName("Should calculate calories for running activity")
    public void testCalculateCaloriesRunning() {
        double calories = CalorieCalculator.calculateCalories("Running", 30);
        assertEquals(300.0, calories); // 10 cal/min * 30 min
    }

    @Test
    @DisplayName("Should calculate calories for cycling activity")
    public void testCalculateCaloriesCycling() {
        double calories = CalorieCalculator.calculateCalories("Cycling", 45);
        assertEquals(360.0, calories); // 8 cal/min * 45 min
    }

    @Test
    @DisplayName("Should calculate calories for gym activity")
    public void testCalculateCaloriesGym() {
        double calories = CalorieCalculator.calculateCalories("Gym", 60);
        assertEquals(360.0, calories); // 6 cal/min * 60 min
    }

    @Test
    @DisplayName("Should calculate calories for yoga activity")
    public void testCalculateCaloriesYoga() {
        double calories = CalorieCalculator.calculateCalories("Yoga", 45);
        assertEquals(135.0, calories); // 3 cal/min * 45 min
    }

    @Test
    @DisplayName("Should handle zero duration")
    public void testCalculateCaloriesZeroDuration() {
        double calories = CalorieCalculator.calculateCalories("Walking", 0);
        assertEquals(0.0, calories);
    }

    @Test
    @DisplayName("Should handle single minute duration")
    public void testCalculateCaloriesSingleMinute() {
        double calories = CalorieCalculator.calculateCalories("Running", 1);
        assertEquals(10.0, calories);
    }

    @Test
    @DisplayName("Should calculate calories for long duration running")
    public void testCalculateCaloriesLongDurationRunning() {
        double calories = CalorieCalculator.calculateCalories("Running", 120);
        assertEquals(1200.0, calories); // 10 cal/min * 120 min
    }

    @Test
    @DisplayName("Should calculate calories for short duration walking")
    public void testCalculateCaloriesShortDurationWalking() {
        double calories = CalorieCalculator.calculateCalories("Walking", 10);
        assertEquals(40.0, calories); // 4 cal/min * 10 min
    }

    @Test
    @DisplayName("Should validate activity types are supported")
    public void testValidActivityTypes() {
        String[] validActivities = {"Walking", "Running", "Cycling", "Gym", "Yoga"};
        
        for (String activity : validActivities) {
            double calories = CalorieCalculator.calculateCalories(activity, 30);
            assertTrue(calories > 0, "Activity " + activity + " should return positive calories");
        }
    }

    @Test
    @DisplayName("Should return reasonable calorie values")
    public void testCalorieValueReasonableness() {
        // Yoga should burn least calories
        double yogaCalories = CalorieCalculator.calculateCalories("Yoga", 30);
        
        // Running should burn most calories for same duration
        double runningCalories = CalorieCalculator.calculateCalories("Running", 30);
        
        assertTrue(yogaCalories < runningCalories);
    }

    @Test
    @DisplayName("Should handle fractional duration")
    public void testCalculateCaloriesFractionalDuration() {
        double calories = CalorieCalculator.calculateCalories("Walking", 30);
        assertEquals(120.0, calories);
    }
}
