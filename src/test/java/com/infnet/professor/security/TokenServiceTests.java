package com.infnet.professor.security;

import com.infnet.professor.models.Professor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class TokenServiceTests {

    @InjectMocks
    private TokenService tokenService;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(tokenService, "jwtSecret", "U2VuaGFTZWd1cmFFc3RyZW1hbWVudGVMb25nYWVGb3J0ZVBhcmFWb2NlVXNhckFnb3JhU2VtRXJyb3MhQDEyMw==");
        ReflectionTestUtils.setField(tokenService, "jwtExpiration", 3600000L);
    }

    @Test
    @DisplayName("Deve gerar um token JWT válido")
    void generateToken_shouldReturnValidTokenString() {
        Professor professor = new Professor();
        professor.setEmail("test@example.com");

        String token = tokenService.generateToken(professor);

        assertNotNull(token);
        assertFalse(token.isEmpty());
    }

    @Test
    @DisplayName("Deve extrair o 'subject' (email) de um token válido")
    void getSubject_shouldReturnEmail_whenTokenIsValid() {
        Professor professor = new Professor();
        professor.setEmail("test@example.com");
        String token = tokenService.generateToken(professor);

        String subject = tokenService.getSubject(token);

        assertEquals("test@example.com", subject);
    }
}