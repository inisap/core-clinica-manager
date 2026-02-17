package br.com.clinica.core.application.usecase.command;


import java.util.UUID;

public record CreateProfissionalCommand(
        UUID tenantId,
        String nome,
        String especialidade
) {}
