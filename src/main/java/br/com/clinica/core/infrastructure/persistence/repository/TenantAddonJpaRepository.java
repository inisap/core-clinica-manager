package br.com.clinica.core.infrastructure.persistence.repository;

import br.com.clinica.core.infrastructure.persistence.entity.TenantAddonEntity;
import br.com.clinica.core.infrastructure.persistence.entity.TenantAddonId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TenantAddonJpaRepository
        extends JpaRepository<TenantAddonEntity, TenantAddonId> {
}
