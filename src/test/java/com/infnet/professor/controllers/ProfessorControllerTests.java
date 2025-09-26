package com.infnet.professor.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.infnet.professor.models.Professor;
import com.infnet.professor.requests.ProfessorRequest;
import com.infnet.professor.security.TokenService;
import com.infnet.professor.services.ProfessorService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProfessorController.class)
class ProfessorControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ProfessorService professorService;

    @MockBean
    private TokenService tokenService;

    @Test
    @DisplayName("Deve criar um professor e retornar status 201 Created")
    @WithMockUser
    void createProfessor_shouldReturnCreated() throws Exception {
        ProfessorRequest request = new ProfessorRequest("new.prof@test.com", "newpassword123");
        Professor createdProfessor = new Professor(1L, "new.prof@test.com", "encodedPassword");
        when(professorService.createProfessor(anyString(), anyString())).thenReturn(createdProfessor);

        mockMvc.perform(post("/api/professors")
                        .with(csrf())

                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.id").value(1L))
                .andExpect(jsonPath("$.data.email").value("new.prof@test.com"))
                .andExpect(jsonPath("$.message").value("Professor criado com sucesso!"));
    }
}