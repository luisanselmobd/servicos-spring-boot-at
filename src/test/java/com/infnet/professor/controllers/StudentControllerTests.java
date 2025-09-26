package com.infnet.professor.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.infnet.professor.requests.StudentRequest;
import com.infnet.professor.responses.StudentResponse;
import com.infnet.professor.security.TokenService;
import com.infnet.professor.services.ProfessorService;
import com.infnet.professor.services.StudentService;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private StudentService studentService;

    @MockBean
    private TokenService tokenService;

    @MockBean
    private ProfessorService professorService;

    @Test
    @DisplayName("POST /api/students - Deve criar um aluno")
    @WithMockUser
    void createStudent_shouldReturnCreated() throws Exception {
        StudentRequest request = new StudentRequest("Jane Doe", "12345678909", "jane.doe@test.com", "9987654321", "456 Park Ave");
        StudentResponse response = new StudentResponse(1L, "Jane Doe", "12345678909", "jane.doe@test.com", "987654321", "456 Park Ave");
        when(studentService.createStudent(any(StudentRequest.class))).thenReturn(response);

        mockMvc.perform(post("/api/students")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.name").value("Jane Doe"));
    }

    @Test
    @DisplayName("GET /api/students - Deve listar todos os alunos")
    @WithMockUser
    void getAllStudents_shouldReturnStudentList() throws Exception {
        StudentResponse response = new StudentResponse(1L, "Jane Doe", "12345678909", "jane.doe@test.com", "987654321", "456 Park Ave");
        when(studentService.getAllStudents()).thenReturn(Collections.singletonList(response));

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data[0].name").value("Jane Doe"));
    }

    @Test
    @DisplayName("GET /api/students/{id} - Deve retornar um aluno por ID")
    @WithMockUser
    void getStudentById_shouldReturnStudent() throws Exception {
        StudentResponse response = new StudentResponse(1L, "Jane Doe", "12345678909", "jane.doe@test.com", "987654321", "456 Park Ave");
        when(studentService.getStudentById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(1L));
    }

}