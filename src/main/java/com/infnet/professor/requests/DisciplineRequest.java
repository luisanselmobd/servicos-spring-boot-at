package com.infnet.professor.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DisciplineRequest(
        @NotBlank(message = "O nome da disciplina não pode ser vazio.")
        @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
        String name,

        @NotBlank(message = "O código da disciplina não pode ser vazio.")
        @Size(min = 3, max = 20, message = "O código deve ter entre 3 e 20 caracteres.")
        String code
) {}