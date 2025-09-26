package com.infnet.professor.services;

import com.infnet.professor.models.Discipline;
import com.infnet.professor.repositories.DisciplineRepository;
import com.infnet.professor.requests.DisciplineRequest;
import com.infnet.professor.responses.DisciplineResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DisciplineServiceTests {

    @Mock
    private DisciplineRepository disciplineRepository;

    @InjectMocks
    private DisciplineService disciplineService;

    private Discipline discipline;
    private DisciplineRequest disciplineRequest;

    @BeforeEach
    void setUp() {
        discipline = new Discipline(1L, "Math", "MATH101");
        disciplineRequest = new DisciplineRequest("Math", "MATH101");
    }

    @Test
    @DisplayName("Deve criar uma disciplina com sucesso")
    void createDiscipline_shouldReturnDisciplineResponse() {
        when(disciplineRepository.save(any(Discipline.class))).thenReturn(discipline);

        DisciplineResponse response = disciplineService.createDiscipline(disciplineRequest);

        assertNotNull(response);
        assertEquals("Math", response.name());
        assertEquals("MATH101", response.code());
    }

    @Test
    @DisplayName("Deve retornar uma lista de todas as disciplinas")
    void getAllDisciplines_shouldReturnListOfDisciplineResponses() {
        when(disciplineRepository.findAll()).thenReturn(List.of(discipline));

        List<DisciplineResponse> responses = disciplineService.getAllDisciplines();

        assertNotNull(responses);
        assertFalse(responses.isEmpty());
        assertEquals(1, responses.size());
    }
}