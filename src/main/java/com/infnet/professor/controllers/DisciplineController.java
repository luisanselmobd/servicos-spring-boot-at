package com.infnet.professor.controllers;
import com.infnet.professor.requests.DisciplineRequest;
import com.infnet.professor.responses.DisciplineResponse;
import com.infnet.professor.responses.ResponseBase;
import com.infnet.professor.services.DisciplineService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/disciplines")
public class DisciplineController {

    @Autowired
    private DisciplineService disciplineService;

    @PostMapping
    public ResponseEntity<ResponseBase<DisciplineResponse>> createDiscipline(@RequestBody  @Valid DisciplineRequest disciplineDTO) {
        DisciplineResponse newDiscipline = disciplineService.createDiscipline(disciplineDTO);
        return new ResponseEntity<>(
                new ResponseBase<>(newDiscipline, "Disciplina criada com sucesso!"),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<ResponseBase<List<DisciplineResponse>>> getAllDisciplines() {
        return ResponseEntity.ok(new ResponseBase<>(disciplineService.getAllDisciplines(), "Lista de disciplinas obtidas com sucesso!"));
    }
}
