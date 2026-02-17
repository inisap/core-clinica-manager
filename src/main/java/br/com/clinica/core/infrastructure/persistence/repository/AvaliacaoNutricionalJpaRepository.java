package br.com.clinica.core.infrastructure.persistence.repository;

import br.com.clinica.core.infrastructure.persistence.entity.AvaliacaoNutricionalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AvaliacaoNutricionalJpaRepository
        extends JpaRepository<AvaliacaoNutricionalEntity, UUID> {
}
