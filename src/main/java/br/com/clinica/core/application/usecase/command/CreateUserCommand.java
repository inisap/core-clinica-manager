package br.com.clinica.core.application.usecase.command;

public record CreateUserCommand(
        String email,
        String password,
        String nome,
        String role
) {}
