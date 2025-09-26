package com.infnet.professor.requests;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CPF;

public record StudentRequest(
        @NotBlank(message = "O nome não pode ser vazio.")
        @Size(min = 3, max = 100, message = "O nome deve ter entre 3 e 100 caracteres.")
        String name,

        @NotBlank(message = "O CPF não pode ser vazio.")
        @CPF(message = "CPF inválido.")
        String cpf,

        @NotBlank(message = "O e-mail не pode ser vazio.")
        @Email(message = "Formato de e-mail inválido.")
        String email,

        @NotBlank(message = "O telefone não pode ser vazio.")
        @Size(min = 10, max = 15, message = "O telefone deve ter entre 10 e 15 caracteres.")
        String phoneNumber,

        @NotBlank(message = "O endereço não pode ser vazio.")
        String address
) {}