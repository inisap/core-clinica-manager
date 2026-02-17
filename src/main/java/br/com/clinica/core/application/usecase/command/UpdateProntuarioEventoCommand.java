package br.com.clinica.core.application.usecase.command;


import java.util.UUID;

public record UpdateProntuarioEventoCommand(
        UUID id,
        UUID tenantId,
        String resumo,
        String dadosJson
) {
}
