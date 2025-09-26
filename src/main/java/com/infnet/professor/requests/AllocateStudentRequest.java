package com.infnet.professor.requests;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record AllocateStudentRequest(
        @NotNull(message = "O ID do aluno é obrigatório.")
        Long studentId,

        @NotNull(message = "O ID da disciplina é obrigatório.")
        Long disciplineId,

        @Min(value = 0, message = "A nota não pode ser menor que 0.")
        @Max(value = 10, message = "A nota не pode ser maior que 10.")
        Double grade
) {}