package br.com.clinica.core.application.usecase.command;

import java.time.LocalDate;
import java.util.UUID;

public record CreatePacienteCommand(
        UUID tenantId,
        String nome,
        String cpf,
        String rg,
        LocalDate dataNascimento,
        String sexo,
        String telefone,
        String email
) {}
