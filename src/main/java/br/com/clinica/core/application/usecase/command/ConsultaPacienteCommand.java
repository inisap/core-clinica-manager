package br.com.clinica.core.application.usecase.command;

import java.util.UUID;

public record ConsultaPacienteCommand(
        UUID tenantId,
        String cpf
) {}
