package br.com.clinica.core.infrastructure.persistence.repository;

import br.com.clinica.core.infrastructure.persistence.entity.SessaoPsicologicaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SessaoPsicologicaJpaRepository
        extends JpaRepository<SessaoPsicologicaEntity, UUID> {
}
