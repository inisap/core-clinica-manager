package br.com.clinica.core.infrastructure.persistence.repository;

import br.com.clinica.core.infrastructure.persistence.entity.PacienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PacienteJpaRepository
        extends JpaRepository<PacienteEntity, UUID> {

    List<PacienteEntity> findByTenantId(UUID tenantId);
}
