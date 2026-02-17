package br.com.clinica.core.domain.repository;

import br.com.clinica.core.domain.model.Paciente;
import br.com.clinica.core.infrastructure.persistence.entity.ConsultaEntity;
import br.com.clinica.core.infrastructure.persistence.entity.PacienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface PacienteRepository extends JpaRepository<PacienteEntity, UUID> {

    Optional<PacienteEntity> findByTenantIdAndCpf(UUID tenantId, String cpf);
}
