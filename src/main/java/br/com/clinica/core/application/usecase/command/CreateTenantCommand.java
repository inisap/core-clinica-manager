package br.com.clinica.core.application.usecase.command;


public record CreateTenantCommand(
        String nome,
        String tipo
) {}
