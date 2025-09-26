package com.infnet.professor.controllers;

import com.infnet.professor.requests.StudentRequest;
import com.infnet.professor.responses.StudentResponse;
import com.infnet.professor.responses.ResponseBase;
import com.infnet.professor.services.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<ResponseBase<StudentResponse>> createStudent(
            @RequestBody @Valid StudentRequest studentDTO) {

        StudentResponse newStudent = studentService.createStudent(studentDTO);

        return new ResponseEntity<>(
                new ResponseBase<>(newStudent, "Aluno criado com sucesso!"),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<ResponseBase<List<StudentResponse>>> getAllStudents() {
        List<StudentResponse> students = studentService.getAllStudents();

        return ResponseEntity.ok(
                new ResponseBase<>(students, "Lista de alunos recuperada com sucesso!")
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseBase<StudentResponse>> getStudentById(@PathVariable Long id) {
        StudentResponse student = studentService.getStudentById(id);

        return ResponseEntity.ok(
                new ResponseBase<>(student, "Aluno recuperado com sucesso!")
        );
    }
}
