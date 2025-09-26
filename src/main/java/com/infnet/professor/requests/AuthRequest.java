package com.infnet.professor.requests;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AuthRequest(
        @Schema(description = "E-mail de login válido do professor",
                example = "professor@professor.com.br",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "O e-mail não pode ser vazio.")
        @Email(message = "Formato de e-mail inválido.")
        String email,

        @Schema(description = "Senha de acesso",
                example = "professor123",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "A senha não pode ser vazia.")
        String password
) {}
