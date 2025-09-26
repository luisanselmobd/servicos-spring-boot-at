package com.infnet.professor.data;

import com.infnet.professor.models.Professor;
import com.infnet.professor.repositories.ProfessorRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class DataSeederTests {

    @Autowired
    private ProfessorRepository professorRepository;

    @Test
    @DisplayName("Deve criar um professor padrão se o banco de dados estiver vazio")
    void run_shouldCreateDefaultProfessor_whenRepositoryIsEmpty() {
        Optional<Professor> foundProfessor = professorRepository.findByEmail("professor@professor.com.br");

        assertTrue(foundProfessor.isPresent(), "O professor padrão deveria ter sido criado pelo DataSeeder");

        Professor professor = foundProfessor.get();
        assertEquals("professor@professor.com.br", professor.getEmail());
        assertNotNull(professor.getPassword());
        assertNotEquals("professor123", professor.getPassword(), "A senha deveria estar criptografada");
        assertTrue(professor.getPassword().startsWith("$2a$"), "A senha deve ser um hash BCrypt");
    }
}