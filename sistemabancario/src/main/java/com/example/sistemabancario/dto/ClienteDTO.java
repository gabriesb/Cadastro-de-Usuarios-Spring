package com.example.sistemabancario.dto;

import java.time.LocalDate;

public record ClienteDTO(
        Long id,
        String nome,
        String cpf,
        String email,
        LocalDate dataNascimento,
        String endereco,
        String telefone
) {}
