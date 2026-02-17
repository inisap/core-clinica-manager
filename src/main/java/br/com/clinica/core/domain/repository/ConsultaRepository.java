package br.com.clinica.core.domain.repository;

import br.com.clinica.core.infrastructure.persistence.entity.ConsultaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface ConsultaRepository extends JpaRepository<ConsultaEntity, UUID> {

    long countByTenantId(UUID tenantId);

    boolean existsByIdAndTenantId(UUID consultaId, UUID tenantId);

    @Modifying
    @Transactional
    @Query("UPDATE ConsultaEntity c SET c.status = 'CANCELADO' WHERE c.id = :consultaId AND c.tenantId = :tenantId")
    void cancelarConsulta(@Param("consultaId") UUID consultaId, @Param("tenantId") UUID tenantId);

    List<UUID> findAllIdsByTenantId(UUID tenantId);
}
