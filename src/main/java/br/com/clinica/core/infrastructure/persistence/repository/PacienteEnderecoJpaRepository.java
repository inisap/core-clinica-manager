package br.com.clinica.core.infrastructure.persistence.repository;

import br.com.clinica.core.infrastructure.persistence.entity.PacienteEnderecoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PacienteEnderecoJpaRepository
        extends JpaRepository<PacienteEnderecoEntity, UUID> {

    List<PacienteEnderecoEntity> findByPacienteId(UUID pacienteId);
}
