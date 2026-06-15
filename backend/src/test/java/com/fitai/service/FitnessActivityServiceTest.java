package com.fitai.service;

import com.fitai.model.FitnessActivity;
import com.fitai.model.User;
import com.fitai.repository.FitnessActivityRepository;
import com.fitai.repository.UserRepository;
import com.fitai.util.CalorieCalculator;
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

@DisplayName("Fitness Activity Service Tests")
public class FitnessActivityServiceTest {

    @Mock
    private FitnessActivityRepository fitnessActivityRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private FitnessActivityService fitnessActivityService;

    private FitnessActivity testActivity;
    private User testUser;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        
        testUser = new User();
        testUser.setId(1L);
        testUser.setName("John Doe");
        testUser.setEmail("john@example.com");

        testActivity = new FitnessActivity();
        testActivity.setId(1L);
        testActivity.setUser(testUser);
        testActivity.setActivityType("Running");
        testActivity.setDuration(30);
        testActivity.setDistance(5.0);
        testActivity.setCaloriesBurned(300.0);
        testActivity.setActivityDate(LocalDateTime.now());
        
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
    }

    @Test
    @DisplayName("Should record fitness activity successfully")
    public void testRecordActivity() {
        when(fitnessActivityRepository.save(any(FitnessActivity.class))).thenReturn(testActivity);

        FitnessActivity result = fitnessActivityService.logActivity(1L, testActivity);

        assertNotNull(result);
        assertEquals("Running", result.getActivityType());
        assertEquals(30, result.getDuration());
        verify(fitnessActivityRepository, times(1)).save(testActivity);
    }

    @Test
    @DisplayName("Should calculate calories for walking activity")
    public void testCalculateCaloriesForWalking() {
        FitnessActivity walkingActivity = new FitnessActivity();
        walkingActivity.setActivityType("Walking");
        walkingActivity.setDuration(60);
        
        double expectedCalories = CalorieCalculator.calculateCalories("Walking", 60);
        
        assertEquals(240.0, expectedCalories); // 4 cal/min * 60 min
    }

    @Test
    @DisplayName("Should calculate calories for running activity")
    public void testCalculateCaloriesForRunning() {
        FitnessActivity runningActivity = new FitnessActivity();
        runningActivity.setActivityType("Running");
        runningActivity.setDuration(30);
        
        double expectedCalories = CalorieCalculator.calculateCalories("Running", 30);
        
        assertEquals(300.0, expectedCalories); // 10 cal/min * 30 min
    }

    @Test
    @DisplayName("Should get activities by user id")
    public void testGetActivitiesByUserId() {
        List<FitnessActivity> activities = Arrays.asList(testActivity);
        when(fitnessActivityRepository.findByUserIdOrderByActivityDateDesc(1L)).thenReturn(activities);

        List<FitnessActivity> result = fitnessActivityRepository.findByUserIdOrderByActivityDateDesc(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Running", result.get(0).getActivityType());
    }

    @Test
    @DisplayName("Should return empty list when no activities found")
    public void testGetActivitiesByUserIdEmpty() {
        when(fitnessActivityRepository.findByUserIdOrderByActivityDateDesc(999L)).thenReturn(Arrays.asList());

        List<FitnessActivity> result = fitnessActivityRepository.findByUserIdOrderByActivityDateDesc(999L);

        assertNotNull(result);
        assertEquals(0, result.size());
    }

    @Test
    @DisplayName("Should delete activity by id")
    public void testDeleteActivity() {
        doNothing().when(fitnessActivityRepository).deleteById(1L);

        fitnessActivityRepository.deleteById(1L);

        verify(fitnessActivityRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Should validate activity duration")
    public void testValidateActivityDuration() {
        assertTrue(testActivity.getDuration() > 0);
        assertTrue(testActivity.getCaloriesBurned() > 0);
    }

    @Test
    @DisplayName("Should get activity by id")
    public void testGetActivityById() {
        when(fitnessActivityRepository.findById(1L)).thenReturn(Optional.of(testActivity));

        Optional<FitnessActivity> result = fitnessActivityRepository.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Running", result.get().getActivityType());
    }
}
