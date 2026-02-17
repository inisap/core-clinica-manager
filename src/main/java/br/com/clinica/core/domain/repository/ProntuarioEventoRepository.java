package br.com.clinica.core.domain.repository;

import br.com.clinica.core.infrastructure.persistence.entity.ProntuarioEventoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ProntuarioEventoRepository extends JpaRepository<ProntuarioEventoEntity, UUID> {

    void findAllByTenantId(UUID tenantId);
}
