package br.com.clinica.core.application.usecase.command;


import java.util.UUID;

public record CreateProntuarioEventoCommand(
        UUID tenantId,
        UUID pacienteId,
        UUID profissionalId,
        UUID consultaId,
        String tipoEvento,
        String resumo,
        String dadosJson
) {}
