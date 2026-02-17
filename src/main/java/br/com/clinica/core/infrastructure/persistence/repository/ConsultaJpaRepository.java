package br.com.clinica.core.infrastructure.persistence.repository;

import br.com.clinica.core.infrastructure.persistence.entity.ConsultaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ConsultaJpaRepository
        extends JpaRepository<ConsultaEntity, UUID> {

    List<ConsultaEntity> findByTenantId(UUID tenantId);
}
