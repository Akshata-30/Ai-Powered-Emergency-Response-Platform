package com.example.sentinel112.service;

import com.example.sentinel112.dto.AuthResponse;
import com.example.sentinel112.dto.RegisterRequest;
import com.example.sentinel112.entity.User;
import com.example.sentinel112.enums.Role;
import com.example.sentinel112.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtService jwtService;

    @InjectMocks
    private AuthService authService;

    @Test
    void register_ShouldCreateUserAndReturnToken() {
        RegisterRequest request = new RegisterRequest();
        request.setName("Akshata");
        request.setEmail("akshata@example.com");
        request.setPassword("password123");
        request.setRole(Role.ADMIN);

        User savedUser = User.builder()
                .id(1L)
                .name("Akshata")
                .email("akshata@example.com")
                .password("encodedPassword")
                .role(Role.ADMIN)
                .build();

        when(userRepository.existsByEmail("akshata@example.com")).thenReturn(false);
        when(passwordEncoder.encode("password123")).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenReturn(savedUser);
        when(jwtService.generateToken(savedUser)).thenReturn("mock-jwt-token");

        AuthResponse response = authService.register(request);

        assertEquals("mock-jwt-token", response.getToken());
        assertEquals("Akshata", response.getName());
        assertEquals("akshata@example.com", response.getEmail());
        assertEquals(Role.ADMIN, response.getRole());

        verify(userRepository).save(any(User.class));
    }

    @Test
    void register_ShouldThrowException_WhenEmailAlreadyExists() {
        RegisterRequest request = new RegisterRequest();
        request.setName("Akshata");
        request.setEmail("akshata@example.com");
        request.setPassword("password123");
        request.setRole(Role.ADMIN);

        when(userRepository.existsByEmail("akshata@example.com")).thenReturn(true);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> authService.register(request)
        );

        assertEquals("Email already registered", exception.getMessage());
        verify(userRepository, never()).save(any(User.class));
    }
}