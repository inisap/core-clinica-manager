package br.com.clinica.core.domain.repository;

import br.com.clinica.core.infrastructure.persistence.entity.ConsultaEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.UUID;


@Repository
public interface AtendimentoRepository
        extends JpaRepository<ConsultaEntity, UUID> {

    @Query("""
    select
      a.pacienteId     as pacienteId,
      p.nome           as pacienteNome,

      a.profissionalId as profissionalId,
      pr.nome          as profissionalNome,
      pr.especialidade as profissionalEspecialidade,

      a.dataHora       as dataHora,
      a.status         as status
    from ConsultaEntity a
    join PacienteEntity p on p.id = a.pacienteId
    join ProfissionalEntity pr on pr.id = a.profissionalId
    where a.tenantId = :tenantId
      and a.dataHora between :inicio and :fim
      and (:profissionalId is null or a.profissionalId = :profissionalId)
    """)
    Page<AtendimentoResumoProjection> buscarResumo(
            UUID tenantId,
            LocalDateTime inicio,
            LocalDateTime fim,
            UUID profissionalId,
            Pageable pageable
    );

}

