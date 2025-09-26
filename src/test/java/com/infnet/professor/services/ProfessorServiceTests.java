package com.infnet.professor.services;

import com.infnet.professor.models.Professor;
import com.infnet.professor.repositories.ProfessorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProfessorServiceTests {

    @Mock
    private ProfessorRepository professorRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private ProfessorService professorService;

    private Professor professor;

    @BeforeEach
    void setUp() {
        professor = new Professor(1L, "test@test.com", "encodedPassword");
    }

    @Test
    @DisplayName("Deve criar um professor com sucesso")
    void createProfessor_shouldReturnSavedProfessor_whenEmailDoesNotExist() {
        when(professorRepository.findByEmail("test@test.com")).thenReturn(Optional.empty());
        when(passwordEncoder.encode("plainPassword")).thenReturn("encodedPassword");
        when(professorRepository.save(any(Professor.class))).thenReturn(professor);

        Professor createdProfessor = professorService.createProfessor("test@test.com", "plainPassword");

        assertNotNull(createdProfessor);
        assertEquals("test@test.com", createdProfessor.getEmail());
        assertEquals("encodedPassword", createdProfessor.getPassword());
        verify(professorRepository, times(1)).save(any(Professor.class));
    }

    @Test
    @DisplayName("Deve lançar exceção ao tentar criar professor com e-mail existente")
    void createProfessor_shouldThrowException_whenEmailAlreadyExists() {
        when(professorRepository.findByEmail("test@test.com")).thenReturn(Optional.of(professor));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            professorService.createProfessor("test@test.com", "plainPassword");
        });

        assertEquals("Já existe um professor cadastrado com o e-mail: test@test.com", exception.getMessage());
        verify(professorRepository, never()).save(any(Professor.class));
    }

    @Test
    @DisplayName("Deve carregar usuário por e-mail com sucesso")
    void loadUserByUsername_shouldReturnUserDetails_whenUserExists() {
        when(professorRepository.findByEmail("test@test.com")).thenReturn(Optional.of(professor));

        UserDetails userDetails = professorService.loadUserByUsername("test@test.com");

        assertNotNull(userDetails);
        assertEquals(professor.getEmail(), userDetails.getUsername());
        assertEquals(professor.getPassword(), userDetails.getPassword());
    }

    @Test
    @DisplayName("Deve lançar exceção ao carregar usuário com e-mail inexistente")
    void loadUserByUsername_shouldThrowException_whenUserDoesNotExist() {
        when(professorRepository.findByEmail("nonexistent@test.com")).thenReturn(Optional.empty());

        assertThrows(UsernameNotFoundException.class, () -> {
            professorService.loadUserByUsername("nonexistent@test.com");
        });
    }
}