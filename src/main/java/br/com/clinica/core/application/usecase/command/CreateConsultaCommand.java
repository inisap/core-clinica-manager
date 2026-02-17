package br.com.clinica.core.application.usecase.command;

import java.time.LocalDateTime;
import java.util.UUID;

public record CreateConsultaCommand(
        UUID tenantId,
        UUID pacienteId,
        UUID profissionalId,
        LocalDateTime dataHora
) {}
