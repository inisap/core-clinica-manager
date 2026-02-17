package br.com.clinica.core.domain.repository;

import java.time.LocalDateTime;
import java.util.UUID;

public interface AtendimentoResumoProjection {

    UUID getPacienteId();
    String getPacienteNome();

    UUID getProfissionalId();
    String getProfissionalNome();
    String getProfissionalEspecialidade();

    LocalDateTime getDataHora();
    String getSituacao();
}
