package com.infnet.professor.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record ProfessorRequest(
    @NotBlank(message = "O e-mail não pode ser vazio.")
    @Email(message = "Formato de e-mail inválido.")
    String email,

    @NotBlank(message = "A senha não pode ser vazia.")
    String password
) {}

