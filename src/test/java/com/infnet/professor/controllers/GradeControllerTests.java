package com.infnet.professor.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.infnet.professor.requests.AllocateStudentRequest;
import com.infnet.professor.requests.AssignGradeRequest;
import com.infnet.professor.responses.GradeResponse;
import com.infnet.professor.security.TokenService;
import com.infnet.professor.services.GradeService;
import com.infnet.professor.services.ProfessorService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(GradeController.class)
class GradeControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private GradeService gradeService;

    @MockBean
    private TokenService tokenService;

    @MockBean
    private ProfessorService professorService;

    @Test
    @DisplayName("POST /api/grades/allocate - Deve alocar um aluno")
    @WithMockUser
    void allocateStudent_shouldReturnCreated() throws Exception {
        AllocateStudentRequest request = new AllocateStudentRequest(1L, 1L, 0.0);
        GradeResponse response = new GradeResponse(1L, 1L, "Student", 1L, "Discipline", 0.0);
        when(gradeService.allocateStudent(any(AllocateStudentRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/grades/allocate")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.gradeId").value(1L));
    }

    @Test
    @DisplayName("PATCH /api/grades/student/{sId}/discipline/{dId} - Deve atribuir uma nota")
    @WithMockUser
    void assignGrade_shouldReturnOk() throws Exception {
        AssignGradeRequest request = new AssignGradeRequest(8.5);
        GradeResponse response = new GradeResponse(1L, 1L, "Student", 1L, "Discipline", 8.5);
        when(gradeService.assignGrade(anyLong(), anyLong(), any(AssignGradeRequest.class))).thenReturn(response);

        mockMvc.perform(patch("/api/grades/student/1/discipline/1")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.grade").value(8.5));
    }
}