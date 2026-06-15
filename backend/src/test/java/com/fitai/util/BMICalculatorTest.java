package com.fitai.util;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("BMI Calculator Tests")
public class BMICalculatorTest {

    @Test
    @DisplayName("Should calculate BMI correctly for normal weight")
    public void testCalculateBMINormal() {
        double bmi = BMICalculator.calculateBMI(70.0, 180.0);
        assertEquals(21.6, bmi, 0.1);
    }

    @Test
    @DisplayName("Should calculate BMI correctly for overweight")
    public void testCalculateBMIOverweight() {
        double bmi = BMICalculator.calculateBMI(85.0, 175.0);
        assertEquals(27.75, bmi, 0.1);
    }

    @Test
    @DisplayName("Should classify BMI as Underweight")
    public void testBMICategoryUnderweight() {
        String category = BMICalculator.getBMICategory(17.5);
        assertEquals("Underweight", category);
    }

    @Test
    @DisplayName("Should classify BMI as Normal")
    public void testBMICategoryNormal() {
        String category = BMICalculator.getBMICategory(22.0);
        assertEquals("Normal", category);
    }

    @Test
    @DisplayName("Should classify BMI as Normal for boundary 18.5")
    public void testBMICategoryNormalBoundary() {
        String category = BMICalculator.getBMICategory(18.5);
        assertEquals("Normal", category);
    }

    @Test
    @DisplayName("Should classify BMI as Overweight")
    public void testBMICategoryOverweight() {
        String category = BMICalculator.getBMICategory(26.5);
        assertEquals("Overweight", category);
    }

    @Test
    @DisplayName("Should classify BMI as Overweight for boundary 25")
    public void testBMICategoryOverweightBoundary() {
        String category = BMICalculator.getBMICategory(25.0);
        assertEquals("Overweight", category);
    }

    @Test
    @DisplayName("Should classify BMI as Obese")
    public void testBMICategoryObese() {
        String category = BMICalculator.getBMICategory(32.0);
        assertEquals("Obese", category);
    }

    @Test
    @DisplayName("Should classify BMI as Obese for boundary 30")
    public void testBMICategoryObeseBoundary() {
        String category = BMICalculator.getBMICategory(30.0);
        assertEquals("Obese", category);
    }

    @Test
    @DisplayName("Should handle edge case with minimum values")
    public void testBMIMinimumValues() {
        double bmi = BMICalculator.calculateBMI(40.0, 200.0);
        assertEquals(10.0, bmi, 0.1);
    }

    @Test
    @DisplayName("Should handle edge case with maximum values")
    public void testBMIMaximumValues() {
        double bmi = BMICalculator.calculateBMI(150.0, 150.0);
        assertEquals(66.67, bmi, 0.1);
    }
}
