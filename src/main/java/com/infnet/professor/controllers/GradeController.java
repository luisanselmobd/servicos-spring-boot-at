package com.infnet.professor.controllers;

import com.infnet.professor.requests.AllocateStudentRequest;
import com.infnet.professor.requests.AssignGradeRequest;
import com.infnet.professor.responses.GradeResponse;
import com.infnet.professor.responses.StudentStatusResponse;
import com.infnet.professor.services.GradeService;
import com.infnet.professor.responses.ResponseBase;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

    @Autowired
    private GradeService gradeService;

    @PostMapping("/allocate")
    public ResponseEntity<ResponseBase<GradeResponse>> allocateStudent(
            @RequestBody @Valid AllocateStudentRequest allocateDTO) {

        GradeResponse response = gradeService.allocateStudent(allocateDTO);

        return new ResponseEntity<>(
                new ResponseBase<>(response, "Aluno alocado com sucesso!"),
                HttpStatus.CREATED
        );
    }

    @PatchMapping("/student/{studentId}/discipline/{disciplineId}")
    public ResponseEntity<ResponseBase<GradeResponse>> assignGrade(
            @PathVariable Long studentId,
            @PathVariable Long disciplineId,
            @RequestBody @Valid AssignGradeRequest gradeDTO) {

        GradeResponse response = gradeService.assignGrade(studentId, disciplineId, gradeDTO);

        return ResponseEntity.ok(
                new ResponseBase<>(response, "Nota atribuída com sucesso!")
        );
    }

    @GetMapping("/discipline/{disciplineId}/approved")
    public ResponseEntity<ResponseBase<List<StudentStatusResponse>>> getApprovedStudents(
            @PathVariable Long disciplineId) {

        List<StudentStatusResponse> approved = gradeService.getApprovedStudents(disciplineId);

        return ResponseEntity.ok(
                new ResponseBase<>(approved, "Lista de alunos aprovados recuperada com sucesso!")
        );
    }

    @GetMapping("/discipline/{disciplineId}/failed")
    public ResponseEntity<ResponseBase<List<StudentStatusResponse>>> getFailedStudents(
            @PathVariable Long disciplineId) {

        List<StudentStatusResponse> failed = gradeService.getFailedStudents(disciplineId);

        return ResponseEntity.ok(
                new ResponseBase<>(failed, "Lista de alunos reprovados recuperada com sucesso!")
        );
    }
}
