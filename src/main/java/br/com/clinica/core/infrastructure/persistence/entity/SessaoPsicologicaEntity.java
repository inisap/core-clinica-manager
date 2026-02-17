package br.com.clinica.core.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "sessao_psicologica")
public class SessaoPsicologicaEntity {

    @Id
    private UUID id;

    @Column(name = "tenant_id", nullable = false)
    private UUID tenantId;

    @Column(name = "prontuario_evento_id", nullable = false)
    private UUID prontuarioEventoId;

    @Column(length = 50)
    private String abordagem;

    @Column(columnDefinition = "TEXT")
    private String queixaPrincipal;

    @Column(columnDefinition = "TEXT")
    private String evolucao;
}
