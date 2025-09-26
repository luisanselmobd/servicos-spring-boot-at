package com.infnet.professor.services;

import com.infnet.professor.requests.StudentRequest;
import com.infnet.professor.responses.StudentResponse;
import com.infnet.professor.models.Student;
import com.infnet.professor.repositories.StudentRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll().stream()
                .map(this::toStudentResponseDTO)
                .collect(Collectors.toList());
    }

    public StudentResponse getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Aluno não encontrado com id: " + id));
        return toStudentResponseDTO(student);
    }

    public StudentResponse createStudent(StudentRequest studentDTO) {
        Student student = new Student();
        student.setName(studentDTO.name());
        student.setCpf(studentDTO.cpf());
        student.setEmail(studentDTO.email());
        student.setPhoneNumber(studentDTO.phoneNumber());
        student.setAddress(studentDTO.address());
        Student savedStudent = studentRepository.save(student);
        return toStudentResponseDTO(savedStudent);
    }

    private StudentResponse toStudentResponseDTO(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getCpf(),
                student.getEmail(),
                student.getPhoneNumber(),
                student.getAddress()
        );
    }
}