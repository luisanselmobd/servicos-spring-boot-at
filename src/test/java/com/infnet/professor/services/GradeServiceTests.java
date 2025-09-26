package com.infnet.professor.services;

import com.infnet.professor.models.Discipline;
import com.infnet.professor.models.Grade;
import com.infnet.professor.models.Student;
import com.infnet.professor.repositories.DisciplineRepository;
import com.infnet.professor.repositories.GradeRepository;
import com.infnet.professor.repositories.StudentRepository;
import com.infnet.professor.requests.AllocateStudentRequest;
import com.infnet.professor.requests.AssignGradeRequest;
import com.infnet.professor.responses.StudentStatusResponse;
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
class GradeServiceTests {

    @Mock
    private GradeRepository gradeRepository;
    @Mock
    private StudentRepository studentRepository;
    @Mock
    private DisciplineRepository disciplineRepository;

    @InjectMocks
    private GradeService gradeService;

    private Student student;
    private Discipline discipline;
    private Grade gradeApproved;
    private Grade gradeFailed;

    @BeforeEach
    void setUp() {
        student = new Student(1L, "Student A", "11122233344", "student.a@test.com", "987654321", "Street A");
        discipline = new Discipline(1L, "Physics", "PHY101");
        gradeApproved = new Grade(1L, student, discipline, 8.5);
        gradeFailed = new Grade(2L, new Student(2L, "Student B", "55566677788", "student.b@test.com", "123456789", "Street B"), discipline, 4.0);
    }

    @Test
    @DisplayName("Deve alocar aluno em disciplina com sucesso")
    void allocateStudent_shouldSucceed() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(disciplineRepository.findById(1L)).thenReturn(Optional.of(discipline));
        when(gradeRepository.findByStudentIdAndDisciplineId(1L, 1L)).thenReturn(Optional.empty());
        when(gradeRepository.save(any(Grade.class))).thenReturn(new Grade(1L, student, discipline, 0.0));

        AllocateStudentRequest request = new AllocateStudentRequest(1L, 1L, null);

        assertNotNull(gradeService.allocateStudent(request));
    }

    @Test
    @DisplayName("Deve lançar exceção ao alocar aluno já alocado")
    void allocateStudent_shouldThrowIllegalStateException_whenAlreadyAllocated() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        when(disciplineRepository.findById(1L)).thenReturn(Optional.of(discipline));
        when(gradeRepository.findByStudentIdAndDisciplineId(1L, 1L)).thenReturn(Optional.of(gradeApproved));

        AllocateStudentRequest request = new AllocateStudentRequest(1L, 1L, null);

        assertThrows(IllegalStateException.class, () -> gradeService.allocateStudent(request));
    }

    @Test
    @DisplayName("Deve atribuir nota com sucesso")
    void assignGrade_shouldSucceed() {
        when(gradeRepository.findByStudentIdAndDisciplineId(1L, 1L)).thenReturn(Optional.of(gradeApproved));
        when(gradeRepository.save(any(Grade.class))).thenReturn(gradeApproved);

        AssignGradeRequest request = new AssignGradeRequest(9.0);

        var response = gradeService.assignGrade(1L, 1L, request);

        assertEquals(9.0, response.grade());
    }

    @Test
    @DisplayName("Deve listar alunos aprovados")
    void getApprovedStudents_shouldReturnOnlyApproved() {
        when(gradeRepository.findByDisciplineId(1L)).thenReturn(List.of(gradeApproved, gradeFailed));

        List<StudentStatusResponse> approved = gradeService.getApprovedStudents(1L);

        assertEquals(1, approved.size());
        assertEquals("Student A", approved.get(0).studentName());
    }

    @Test
    @DisplayName("Deve listar alunos reprovados")
    void getFailedStudents_shouldReturnOnlyFailed() {
        when(gradeRepository.findByDisciplineId(1L)).thenReturn(List.of(gradeApproved, gradeFailed));

        List<StudentStatusResponse> failed = gradeService.getFailedStudents(1L);

        assertEquals(1, failed.size());
        assertEquals("Student B", failed.get(0).studentName());
    }
}