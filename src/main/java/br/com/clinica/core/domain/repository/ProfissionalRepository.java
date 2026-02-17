package br.com.clinica.core.domain.repository;

import br.com.clinica.core.infrastructure.persistence.entity.ProfissionalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ProfissionalRepository extends JpaRepository<ProfissionalEntity, UUID> {

    Optional<ProfissionalEntity> findByTenantIdAndRegistroProfissional(UUID tenantId, String registroProfissional);

    List<ProfissionalEntity> findAllByTenantId(UUID tenantId);
}
