package com.infnet.professor.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.infnet.professor.requests.DisciplineRequest;
import com.infnet.professor.responses.DisciplineResponse;
import com.infnet.professor.security.TokenService;
import com.infnet.professor.services.DisciplineService;
import com.infnet.professor.services.ProfessorService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(DisciplineController.class)
class DisciplineControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private DisciplineService disciplineService;

    @MockBean
    private TokenService tokenService;

    @MockBean
    private ProfessorService professorService;

    @Test
    @DisplayName("POST /api/disciplines - Deve criar uma disciplina")
    @WithMockUser
    void createDiscipline_shouldReturnCreated() throws Exception {
        DisciplineRequest request = new DisciplineRequest("Calculus I", "CALC101");
        DisciplineResponse response = new DisciplineResponse(1L, "Calculus I", "CALC101");
        when(disciplineService.createDiscipline(any(DisciplineRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/disciplines")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.code").value("CALC101"));
    }

    @Test
    @DisplayName("GET /api/disciplines - Deve listar todas as disciplinas")
    @WithMockUser
    void getAllDisciplines_shouldReturnDisciplineList() throws Exception {
        DisciplineResponse response = new DisciplineResponse(1L, "Calculus I", "CALC101");
        when(disciplineService.getAllDisciplines()).thenReturn(Collections.singletonList(response));

        mockMvc.perform(get("/api/disciplines"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].name").value("Calculus I"));
    }
}