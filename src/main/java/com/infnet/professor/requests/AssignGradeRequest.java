package com.infnet.professor.requests;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record AssignGradeRequest(
        @NotNull(message = "A nota é obrigatória.")
        @Min(value = 0, message = "A nota não pode ser menor que 0.")
        @Max(value = 10, message = "A nota не pode ser maior que 10.")
        Double grade
) {}
