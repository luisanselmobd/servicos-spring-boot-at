package com.infnet.professor.services;

import com.infnet.professor.models.Professor;
import com.infnet.professor.repositories.ProfessorRepository;
import com.infnet.professor.requests.AuthRequest;
import com.infnet.professor.responses.AuthResponse;
import com.infnet.professor.security.TokenService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;

import java.util.ArrayList;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthServiceTests {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private ProfessorRepository professorRepository;

    @Mock
    private TokenService tokenService;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private AuthService authService;

    @Test
    @DisplayName("Deve realizar login com sucesso e retornar um token")
    void login_shouldReturnAuthResponseWithToken_whenCredentialsAreValid() {
        AuthRequest authRequest = new AuthRequest("user@test.com", "password");
        Professor professor = new Professor(1L, "user@test.com", "encodedPassword");
        User userDetails = new User("user@test.com", "encodedPassword", new ArrayList<>());

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class))).thenReturn(authentication);
        when(authentication.getPrincipal()).thenReturn(userDetails);
        when(professorRepository.findByEmail("user@test.com")).thenReturn(Optional.of(professor));
        when(tokenService.generateToken(professor)).thenReturn("sample.jwt.token");

        AuthResponse response = authService.login(authRequest);

        assertNotNull(response);
        assertEquals("sample.jwt.token", response.token());
    }
}