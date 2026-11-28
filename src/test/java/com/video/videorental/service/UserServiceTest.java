package com.video.videorental.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import com.video.videorental.dto.RegisterRequest;
import com.video.videorental.dto.RegisterResponse;
import com.video.videorental.entity.UserEntity;
import com.video.videorental.enums.Role;
import com.video.videorental.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void registerUser_shouldDefaultRoleToCustomerAndEncodePassword() {
        RegisterRequest request = new RegisterRequest();
        request.setEmail("customer@example.com");
        request.setPassword("secret123");
        request.setFirstName("Aarav");
        request.setLastName("Sharma");

        when(userRepository.existsByEmail("customer@example.com")).thenReturn(false);
        when(passwordEncoder.encode("secret123")).thenReturn("$2a$10$encodedHash");
        when(userRepository.save(any(UserEntity.class))).thenAnswer(invocation -> {
            UserEntity saved = invocation.getArgument(0);
            saved.setId(1L);
            return saved;
        });

        RegisterResponse response = userService.registerUser(request);

        assertEquals(1L, response.getId());
        assertEquals("customer@example.com", response.getEmail());
        assertEquals(Role.CUSTOMER, response.getRole());
        verify(passwordEncoder).encode("secret123");
        verify(userRepository).save(any(UserEntity.class));
    }

    @Test
    void registerUser_shouldThrowWhenEmailAlreadyExists() {
        RegisterRequest request = new RegisterRequest();
        request.setEmail("duplicate@example.com");
        request.setPassword("secret123");
        request.setFirstName("Aarav");
        request.setLastName("Sharma");

        when(userRepository.existsByEmail("duplicate@example.com")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> userService.registerUser(request));
        verify(userRepository, never()).save(any());
    }
}