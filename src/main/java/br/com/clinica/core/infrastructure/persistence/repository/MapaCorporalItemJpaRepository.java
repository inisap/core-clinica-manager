package br.com.clinica.core.infrastructure.persistence.repository;

import br.com.clinica.core.infrastructure.persistence.entity.MapaCorporalItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface MapaCorporalItemJpaRepository
        extends JpaRepository<MapaCorporalItemEntity, UUID> {

    List<MapaCorporalItemEntity> findByProntuarioEventoId(UUID prontuarioEventoId);
}
