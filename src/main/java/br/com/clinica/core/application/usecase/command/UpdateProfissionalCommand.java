package br.com.clinica.core.application.usecase.command;

import java.util.UUID;

public record UpdateProfissionalCommand(
        UUID tenantId,
        UUID usuarioId,
        String nome,
        String especialidade,
        String registroProfissional
) {}
