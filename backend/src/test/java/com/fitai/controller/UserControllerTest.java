package com.fitai.controller;

import com.fitai.model.User;
import com.fitai.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@DisplayName("User Controller Tests")
public class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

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
    @DisplayName("Should register user via controller")
    public void testRegisterUserController() {
        when(userService.registerUser(any(User.class))).thenReturn(testUser);

        ResponseEntity<?> response = userController.registerUser(testUser);

        assertNotNull(response);
        assertEquals(201, response.getStatusCodeValue());
        verify(userService, times(1)).registerUser(testUser);
    }

    @Test
    @DisplayName("Should authenticate user via controller")
    public void testLoginUserController() {
        when(userService.loginUser("john@example.com", "password123")).thenReturn(Optional.of(testUser));

        LoginRequest loginRequest = new LoginRequest();
        loginRequest.setEmail("john@example.com");
        loginRequest.setPassword("password123");
        ResponseEntity<?> response = userController.loginUser(loginRequest);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    @DisplayName("Should get user by id via controller")
    public void testGetUserByIdController() {
        when(userService.getUserById(1L)).thenReturn(Optional.of(testUser));

        ResponseEntity<?> response = userController.getUserById(1L);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    @DisplayName("Should return 404 when user not found")
    public void testGetUserByIdNotFound() {
        when(userService.getUserById(999L)).thenReturn(Optional.empty());

        ResponseEntity<?> response = userController.getUserById(999L);

        assertNotNull(response);
        assertEquals(404, response.getStatusCodeValue());
    }

    @Test
    @DisplayName("Should update user via controller")
    public void testUpdateUserController() {
        User updatedUser = new User();
        updatedUser.setName("Jane Doe");
        updatedUser.setWeight(72.0);

        when(userService.updateUser(1L, updatedUser)).thenReturn(updatedUser);

        ResponseEntity<?> response = userController.updateUser(1L, updatedUser);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
    }

    @Test
    @DisplayName("Should delete user via controller")
    public void testDeleteUserController() {
        doNothing().when(userService).deleteUser(1L);

        ResponseEntity<?> response = userController.deleteUser(1L);

        assertNotNull(response);
        assertEquals(204, response.getStatusCodeValue());
        verify(userService, times(1)).deleteUser(1L);
    }

    @Test
    @DisplayName("Should validate user registration request")
    public void testValidateUserRegistration() {
        assertNotNull(testUser.getName());
        assertNotNull(testUser.getEmail());
        assertNotNull(testUser.getPassword());
        assertTrue(testUser.getAge() > 0);
    }
}
