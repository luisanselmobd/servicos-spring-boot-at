package com.infnet.professor.services;

import com.infnet.professor.models.Student;
import com.infnet.professor.repositories.StudentRepository;
import com.infnet.professor.requests.StudentRequest;
import com.infnet.professor.responses.StudentResponse;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class StudentServiceTests {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    private Student student;
    private StudentRequest studentRequest;

    @BeforeEach
    void setUp() {
        student = new Student(1L, "John Doe", "12345678900", "john.doe@test.com", "123456789", "123 Main St");
        studentRequest = new StudentRequest("John Doe", "12345678900", "john.doe@test.com", "123456789", "123 Main St");
    }

    @Test
    @DisplayName("Deve criar um aluno com sucesso")
    void createStudent_shouldReturnStudentResponse() {
        when(studentRepository.save(any(Student.class))).thenReturn(student);

        StudentResponse response = studentService.createStudent(studentRequest);

        assertNotNull(response);
        assertEquals(student.getName(), response.name());
        assertEquals(student.getCpf(), response.cpf());
    }

    @Test
    @DisplayName("Deve retornar uma lista de todos os alunos")
    void getAllStudents_shouldReturnListOfStudentResponses() {
        when(studentRepository.findAll()).thenReturn(List.of(student));

        List<StudentResponse> responses = studentService.getAllStudents();

        assertNotNull(responses);
        assertFalse(responses.isEmpty());
        assertEquals(1, responses.size());
        assertEquals("John Doe", responses.get(0).name());
    }

    @Test
    @DisplayName("Deve retornar um aluno por ID")
    void getStudentById_shouldReturnStudentResponse_whenFound() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        StudentResponse response = studentService.getStudentById(1L);

        assertNotNull(response);
        assertEquals(1L, response.id());
    }

    @Test
    @DisplayName("Deve lançar exceção ao buscar aluno por ID inexistente")
    void getStudentById_shouldThrowEntityNotFoundException_whenNotFound() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> {
            studentService.getStudentById(99L);
        });
    }
}