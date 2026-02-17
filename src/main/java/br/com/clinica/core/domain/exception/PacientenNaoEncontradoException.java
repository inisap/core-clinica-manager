package br.com.clinica.core.domain.exception;

public class PacientenNaoEncontradoException extends RuntimeException {

    public PacientenNaoEncontradoException() {
        super ("Paciente nao encontrado!");
    }
}
