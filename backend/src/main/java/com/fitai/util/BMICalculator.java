package com.fitai.util;

public class BMICalculator {
    
    public static double calculateBMI(double weight, double height) {
        if (height <= 0) {
            throw new IllegalArgumentException("Height must be positive");
        }
        double heightInMeters = height / 100;
        return weight / (heightInMeters * heightInMeters);
    }
    
    public static String getBMICategory(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }
}
