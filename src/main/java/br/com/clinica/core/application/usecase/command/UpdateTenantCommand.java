package br.com.clinica.core.application.usecase.command;


import java.util.UUID;

public record UpdateTenantCommand(
        UUID tenantId,
        String nome
) {
}
