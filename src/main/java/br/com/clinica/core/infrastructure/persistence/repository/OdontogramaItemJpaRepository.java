package br.com.clinica.core.infrastructure.persistence.repository;

import br.com.clinica.core.infrastructure.persistence.entity.OdontogramaItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface OdontogramaItemJpaRepository
        extends JpaRepository<OdontogramaItemEntity, UUID> {

    List<OdontogramaItemEntity> findByProntuarioEventoId(UUID prontuarioEventoId);
}
