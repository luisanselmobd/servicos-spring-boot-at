package com.infnet.professor.controllers;

import com.infnet.professor.requests.ProfessorRequest;
import com.infnet.professor.responses.ProfessorResponse;
import com.infnet.professor.responses.ResponseBase;
import com.infnet.professor.services.ProfessorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/professors")
public class ProfessorController {

    @Autowired
    private ProfessorService professorService;

    @PostMapping
    public ResponseEntity<ResponseBase<ProfessorResponse>> createProfessor(
            @Valid @RequestBody ProfessorRequest request) {

        var professor = professorService.createProfessor(request.email(), request.password());

        var response = new ProfessorResponse(professor.getId(), professor.getEmail());

        return new ResponseEntity<>(
                new ResponseBase<>(response, "Professor criado com sucesso!"),
                HttpStatus.CREATED
        );
    }
}
