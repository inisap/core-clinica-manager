package br.com.clinica.core.infrastructure.persistence.repository;

import br.com.clinica.core.infrastructure.persistence.entity.ProfissionalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProfissionalJpaRepository
        extends JpaRepository<ProfissionalEntity, UUID> {

    List<ProfissionalEntity> findByTenantId(UUID tenantId);
}
