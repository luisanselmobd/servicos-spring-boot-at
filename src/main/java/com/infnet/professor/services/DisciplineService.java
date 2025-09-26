package com.infnet.professor.services;

import com.infnet.professor.requests.DisciplineRequest;
import com.infnet.professor.responses.DisciplineResponse;
import com.infnet.professor.models.Discipline;
import com.infnet.professor.repositories.DisciplineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DisciplineService {

    @Autowired
    private DisciplineRepository disciplineRepository;

    public List<DisciplineResponse> getAllDisciplines() {
        return disciplineRepository.findAll().stream()
                .map(this::toDisciplineResponseDTO)
                .collect(Collectors.toList());
    }

    public DisciplineResponse createDiscipline(DisciplineRequest disciplineDTO) {
        Discipline discipline = new Discipline();
        discipline.setName(disciplineDTO.name());
        discipline.setCode(disciplineDTO.code());
        Discipline savedDiscipline = disciplineRepository.save(discipline);
        return toDisciplineResponseDTO(savedDiscipline);
    }

    private DisciplineResponse toDisciplineResponseDTO(Discipline discipline) {
        return new DisciplineResponse(discipline.getId(), discipline.getName(), discipline.getCode());
    }
}
