package br.com.clinica.core.application.usecase.command;


import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record BuscarAtendimentosCommand(
        UUID tenantId,
        Integer page,
        Integer size,
        String sort,
        LocalDateTime dataInicio,
        LocalDateTime dataFim,
        UUID profissionalId
) {}


