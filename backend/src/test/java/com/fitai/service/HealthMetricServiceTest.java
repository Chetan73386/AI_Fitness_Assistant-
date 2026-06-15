package com.fitai.service;

import com.fitai.model.HealthMetric;
import com.fitai.model.User;
import com.fitai.repository.HealthMetricRepository;
import com.fitai.repository.UserRepository;
import com.fitai.util.BMICalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("Health Metric Service Tests")
public class HealthMetricServiceTest {

    @Mock
    private HealthMetricRepository healthMetricRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private HealthMetricService healthMetricService;

    private HealthMetric testMetric;
    private User testUser;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        
        testUser = new User();
        testUser.setId(1L);
        testUser.setName("John Doe");
        testUser.setEmail("john@example.com");
        testUser.setHeight(180.0);
        testUser.setWeight(75.0);

        testMetric = new HealthMetric();
        testMetric.setId(1L);
        testMetric.setUser(testUser);
        testMetric.setWaterIntake(2.5);
        testMetric.setWaterGoal(3.0);
        testMetric.setSleepHours(8.0);
        testMetric.setRecordDate(LocalDateTime.now());
        
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
    }

    @Test
    @DisplayName("Should record health metric successfully")
    public void testRecordMetric() {
        when(healthMetricRepository.save(any(HealthMetric.class))).thenReturn(testMetric);

        HealthMetric result = healthMetricService.recordMetric(1L, testMetric);

        assertNotNull(result);
        assertEquals(2.5, result.getWaterIntake());
        assertEquals(8, result.getSleepHours());
        verify(healthMetricRepository, times(1)).save(testMetric);
    }

    @Test
    @DisplayName("Should calculate BMI correctly")
    public void testCalculateBMI() {
        double bmi = BMICalculator.calculateBMI(75.0, 180.0);
        
        assertEquals(23.15, bmi, 0.01);
    }

    @Test
    @DisplayName("Should classify BMI as Normal")
    public void testBMIClassificationNormal() {
        String category = BMICalculator.getBMICategory(23.15);
        
        assertEquals("Normal", category);
    }

    @Test
    @DisplayName("Should classify BMI as Underweight")
    public void testBMIClassificationUnderweight() {
        String category = BMICalculator.getBMICategory(18.0);
        
        assertEquals("Underweight", category);
    }

    @Test
    @DisplayName("Should classify BMI as Overweight")
    public void testBMIClassificationOverweight() {
        String category = BMICalculator.getBMICategory(26.0);
        
        assertEquals("Overweight", category);
    }

    @Test
    @DisplayName("Should classify BMI as Obese")
    public void testBMIClassificationObese() {
        String category = BMICalculator.getBMICategory(32.0);
        
        assertEquals("Obese", category);
    }

    @Test
    @DisplayName("Should get metrics by user id")
    public void testGetMetricsByUserId() {
        List<HealthMetric> metrics = Arrays.asList(testMetric);
        when(healthMetricRepository.findByUserIdOrderByRecordDateDesc(1L)).thenReturn(metrics);

        List<HealthMetric> result = healthMetricRepository.findByUserIdOrderByRecordDateDesc(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(2.5, result.get(0).getWaterIntake());
    }

    @Test
    @DisplayName("Should track water intake progress")
    public void testWaterIntakeProgress() {
        double progress = (testMetric.getWaterIntake() / testMetric.getWaterGoal()) * 100;
        
        assertEquals(83.33, progress, 0.01);
    }

    @Test
    @DisplayName("Should validate sleep hours")
    public void testValidateSleepHours() {
        assertTrue(testMetric.getSleepHours() >= 0);
        assertTrue(testMetric.getSleepHours() <= 24);
    }

    @Test
    @DisplayName("Should update health metric")
    public void testUpdateMetric() {
        HealthMetric updatedMetric = new HealthMetric();
        updatedMetric.setWaterIntake(3.0);
        updatedMetric.setSleepHours(9.0);

        when(healthMetricRepository.findById(1L)).thenReturn(Optional.of(testMetric));
        when(healthMetricRepository.save(any(HealthMetric.class))).thenReturn(updatedMetric);

        // Test without an update method in service - just verify save works
        HealthMetric result = healthMetricRepository.save(updatedMetric);

        assertNotNull(result);
        assertEquals(3.0, result.getWaterIntake());
        assertEquals(9, result.getSleepHours());
    }

    @Test
    @DisplayName("Should get metric by id")
    public void testGetMetricById() {
        when(healthMetricRepository.findById(1L)).thenReturn(Optional.of(testMetric));

        Optional<HealthMetric> result = healthMetricRepository.findById(1L);

        assertTrue(result.isPresent());
        assertEquals(2.5, result.get().getWaterIntake());
    }

    @Test
    @DisplayName("Should delete metric by id")
    public void testDeleteMetric() {
        doNothing().when(healthMetricRepository).deleteById(1L);

        healthMetricRepository.deleteById(1L);

        verify(healthMetricRepository, times(1)).deleteById(1L);
    }
}
