package br.com.clinica.core.infrastructure.persistence.repository;

import br.com.clinica.core.infrastructure.persistence.entity.ProntuarioEventoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProntuarioEventoJpaRepository
        extends JpaRepository<ProntuarioEventoEntity, UUID> {

    List<ProntuarioEventoEntity> findByTenantId(UUID tenantId);

    List<ProntuarioEventoEntity> findByPacienteId(UUID pacienteId);
}
