package com.infnet.professor.services;

import com.infnet.professor.requests.AllocateStudentRequest;
import com.infnet.professor.requests.AssignGradeRequest;
import com.infnet.professor.responses.GradeResponse;
import com.infnet.professor.responses.StudentStatusResponse;
import com.infnet.professor.models.Discipline;
import com.infnet.professor.models.Grade;
import com.infnet.professor.models.Student;
import com.infnet.professor.repositories.DisciplineRepository;
import com.infnet.professor.repositories.GradeRepository;
import com.infnet.professor.repositories.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class GradeService {

    @Autowired
    private GradeRepository gradeRepository;
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private DisciplineRepository disciplineRepository;

    public GradeResponse allocateStudent(AllocateStudentRequest allocateDTO) {
        Student student = studentRepository.findById(allocateDTO.studentId())
                .orElseThrow(() -> new EntityNotFoundException("Aluno não encontrado com id: " + allocateDTO.studentId()));

        Discipline discipline = disciplineRepository.findById(allocateDTO.disciplineId())
                .orElseThrow(() -> new EntityNotFoundException("Disciplina não encontrada com id: " + allocateDTO.disciplineId()));

        gradeRepository.findByStudentIdAndDisciplineId(student.getId(), discipline.getId())
                .ifPresent(g -> { throw new IllegalStateException("Aluno já alocado nesta disciplina."); });

        Grade newGrade = new Grade(null, student, discipline, Objects.requireNonNullElse(allocateDTO.grade(), 0.0));
        Grade savedGrade = gradeRepository.save(newGrade);

        return toGradeResponseDTO(savedGrade);
    }

    public GradeResponse assignGrade(Long studentId, Long disciplineId, AssignGradeRequest gradeDTO) {
        Grade grade = gradeRepository.findByStudentIdAndDisciplineId(studentId, disciplineId)
                .orElseThrow(() -> new EntityNotFoundException("Matrícula não encontrada para o aluno e disciplina informados."));

        grade.setGrade(gradeDTO.grade());
        Grade updatedGrade = gradeRepository.save(grade);

        return toGradeResponseDTO(updatedGrade);
    }

    public List<StudentStatusResponse> getApprovedStudents(Long disciplineId) {
        return gradeRepository.findByDisciplineId(disciplineId).stream()
                .filter(grade -> grade.getGrade() >= 7.0)
                .map(this::toStudentStatusDTO)
                .collect(Collectors.toList());
    }

    public List<StudentStatusResponse> getFailedStudents(Long disciplineId) {
        return gradeRepository.findByDisciplineId(disciplineId).stream()
                .filter(grade -> grade.getGrade() < 7.0)
                .map(this::toStudentStatusDTO)
                .collect(Collectors.toList());
    }

    private GradeResponse toGradeResponseDTO(Grade grade) {
        return new GradeResponse(
                grade.getId(),
                grade.getStudent().getId(),
                grade.getStudent().getName(),
                grade.getDiscipline().getId(),
                grade.getDiscipline().getName(),
                grade.getGrade()
        );
    }

    private StudentStatusResponse toStudentStatusDTO(Grade grade) {
        return new StudentStatusResponse(
                grade.getStudent().getId(),
                grade.getStudent().getName(),
                grade.getStudent().getCpf(),
                grade.getGrade()
        );
    }
}