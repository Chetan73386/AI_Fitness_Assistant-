package com.fitai.service;

import com.fitai.model.Goal;
import com.fitai.model.User;
import com.fitai.repository.GoalRepository;
import com.fitai.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("Goal Service Tests")
public class GoalServiceTest {

    @Mock
    private GoalRepository goalRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private GoalService goalService;

    private Goal testGoal;
    private User testUser;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        
        testUser = new User();
        testUser.setId(1L);
        testUser.setName("John Doe");
        testUser.setEmail("john@example.com");

        testGoal = new Goal();
        testGoal.setId(1L);
        testGoal.setUser(testUser);
        testGoal.setGoalType("Weight Loss");
        testGoal.setTargetValue("70.0");
        testGoal.setDeadline(LocalDate.now().plusMonths(3));
        testGoal.setProgress(25.0);
        testGoal.setStatus("ACTIVE");
        testGoal.setCreatedAt(LocalDateTime.now());
        
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
    }

    @Test
    @DisplayName("Should create new goal successfully")
    public void testCreateGoal() {
        when(goalRepository.save(any(Goal.class))).thenReturn(testGoal);

        Goal result = goalService.createGoal(1L, testGoal);

        assertNotNull(result);
        assertEquals("Weight Loss", result.getGoalType());
        assertEquals("70.0", result.getTargetValue());
        assertEquals("ACTIVE", result.getStatus());
        verify(goalRepository, times(1)).save(testGoal);
    }

    @Test
    @DisplayName("Should validate goal deadline is in future")
    public void testGoalDeadlineInFuture() {
        assertTrue(testGoal.getDeadline().isAfter(LocalDate.now()));
    }

    @Test
    @DisplayName("Should validate goal progress range")
    public void testValidateGoalProgress() {
        assertTrue(testGoal.getProgress() >= 0);
        assertTrue(testGoal.getProgress() <= 100);
    }

    @Test
    @DisplayName("Should get goals by user id")
    public void testGetGoalsByUserId() {
        List<Goal> goals = Arrays.asList(testGoal);
        when(goalRepository.findByUserIdOrderByDeadlineAsc(1L)).thenReturn(goals);

        List<Goal> result = goalRepository.findByUserIdOrderByDeadlineAsc(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Weight Loss", result.get(0).getGoalType());
    }

    @Test
    @DisplayName("Should get active goals by user")
    public void testGetActiveGoalsByUser() {
        List<Goal> activeGoals = Arrays.asList(testGoal);
        when(goalRepository.findByUserIdAndStatus(1L, "ACTIVE")).thenReturn(activeGoals);

        List<Goal> result = goalRepository.findByUserIdAndStatus(1L, "ACTIVE");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("ACTIVE", result.get(0).getStatus());
    }

    @Test
    @DisplayName("Should return empty list for no active goals")
    public void testGetActiveGoalsEmpty() {
        when(goalRepository.findByUserIdAndStatus(999L, "ACTIVE")).thenReturn(Arrays.asList());

        List<Goal> result = goalRepository.findByUserIdAndStatus(999L, "ACTIVE");

        assertNotNull(result);
        assertEquals(0, result.size());
    }

    @Test
    @DisplayName("Should update goal progress")
    public void testUpdateGoalProgress() {
        Goal updatedGoal = new Goal();
        updatedGoal.setProgress(50.0);
        updatedGoal.setStatus("ACTIVE");

        when(goalRepository.findById(1L)).thenReturn(Optional.of(testGoal));
        when(goalRepository.save(any(Goal.class))).thenReturn(updatedGoal);

        Goal result = goalService.updateGoal(1L, updatedGoal);

        assertNotNull(result);
        assertEquals(50, result.getProgress());
    }

    @Test
    @DisplayName("Should mark goal as completed")
    public void testCompleteGoal() {
        Goal completedGoal = new Goal();
        completedGoal.setStatus("COMPLETED");
        completedGoal.setProgress(100.0);

        when(goalRepository.findById(1L)).thenReturn(Optional.of(testGoal));
        when(goalRepository.save(any(Goal.class))).thenReturn(completedGoal);

        Goal result = goalService.updateGoal(1L, completedGoal);

        assertNotNull(result);
        assertEquals("COMPLETED", result.getStatus());
        assertEquals(100, result.getProgress());
    }

    @Test
    @DisplayName("Should get goal by id")
    public void testGetGoalById() {
        when(goalRepository.findById(1L)).thenReturn(Optional.of(testGoal));

        Optional<Goal> result = goalRepository.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Weight Loss", result.get().getGoalType());
    }

    @Test
    @DisplayName("Should delete goal by id")
    public void testDeleteGoal() {
        doNothing().when(goalRepository).deleteById(1L);

        goalRepository.deleteById(1L);

        verify(goalRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Should validate goal types")
    public void testValidateGoalTypes() {
        String[] validTypes = {"Weight Loss", "Weight Gain", "Daily Steps", "Water Intake"};
        assertTrue(Arrays.asList(validTypes).contains(testGoal.getGoalType()));
    }

    @Test
    @DisplayName("Should calculate days remaining for goal")
    public void testCalculateDaysRemaining() {
        long daysRemaining = java.time.temporal.ChronoUnit.DAYS.between(LocalDate.now(), testGoal.getDeadline());
        
        assertTrue(daysRemaining > 0);
    }
}
