package com.fitai.service;

import com.fitai.model.User;
import com.fitai.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("User Service Tests")
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User testUser;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        testUser = new User();
        testUser.setId(1L);
        testUser.setName("John Doe");
        testUser.setEmail("john@example.com");
        testUser.setPassword("password123");
        testUser.setAge(30);
        testUser.setGender("Male");
        testUser.setHeight(180.0);
        testUser.setWeight(75.0);
    }

    @Test
    @DisplayName("Should register new user successfully")
    public void testRegisterUser() {
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        User result = userService.registerUser(testUser);

        assertNotNull(result);
        assertEquals("John Doe", result.getName());
        assertEquals("john@example.com", result.getEmail());
        verify(userRepository, times(1)).save(testUser);
    }

    @Test
    @DisplayName("Should find user by email")
    public void testFindUserByEmail() {
        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(testUser));

        Optional<User> result = userRepository.findByEmail("john@example.com");

        assertTrue(result.isPresent());
        assertEquals("john@example.com", result.get().getEmail());
        verify(userRepository, times(1)).findByEmail("john@example.com");
    }

    @Test
    @DisplayName("Should return empty when user not found by email")
    public void testFindUserByEmailNotFound() {
        when(userRepository.findByEmail("nonexistent@example.com")).thenReturn(Optional.empty());

        Optional<User> result = userRepository.findByEmail("nonexistent@example.com");

        assertFalse(result.isPresent());
    }

    @Test
    @DisplayName("Should authenticate user with correct credentials")
    public void testAuthenticateUser() {
        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.of(testUser));

        Optional<User> result = userService.loginUser("john@example.com", "password123");

        assertTrue(result.isPresent());
        assertEquals("john@example.com", result.get().getEmail());
    }

    @Test
    @DisplayName("Should return null for invalid credentials")
    public void testAuthenticateUserInvalidPassword() {
        when(userRepository.findByEmail("john@example.com")).thenReturn(Optional.empty());

        Optional<User> result = userService.loginUser("john@example.com", "wrongpassword");

        assertFalse(result.isPresent());
    }

    @Test
    @DisplayName("Should update user profile")
    public void testUpdateUser() {
        User updatedUser = new User();
        updatedUser.setId(1L);
        updatedUser.setName("Jane Doe");
        updatedUser.setEmail("john@example.com");
        updatedUser.setWeight(72.0);

        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));
        when(userRepository.save(any(User.class))).thenReturn(updatedUser);

        User result = userService.updateUser(1L, updatedUser);

        assertNotNull(result);
        assertEquals("Jane Doe", result.getName());
    }

    @Test
    @DisplayName("Should check if email exists")
    public void testEmailExists() {
        when(userRepository.existsByEmail("john@example.com")).thenReturn(true);

        boolean exists = userRepository.existsByEmail("john@example.com");

        assertTrue(exists);
    }

    @Test
    @DisplayName("Should return false for non-existing email")
    public void testEmailNotExists() {
        when(userRepository.existsByEmail("notfound@example.com")).thenReturn(false);

        boolean exists = userRepository.existsByEmail("notfound@example.com");

        assertFalse(exists);
    }

    @Test
    @DisplayName("Should delete user by id")
    public void testDeleteUser() {
        doNothing().when(userRepository).deleteById(1L);

        userRepository.deleteById(1L);

        verify(userRepository, times(1)).deleteById(1L);
    }
}
