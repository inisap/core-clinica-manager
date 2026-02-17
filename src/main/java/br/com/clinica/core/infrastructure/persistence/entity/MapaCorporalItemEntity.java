package br.com.clinica.core.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "mapa_corporal_item")
public class MapaCorporalItemEntity {

    @Id
    private UUID id;

    @Column(name = "tenant_id", nullable = false)
    private UUID tenantId;

    @Column(name = "prontuario_evento_id", nullable = false)
    private UUID prontuarioEventoId;

    @Column(length = 50)
    private String regiao;

    @Column(length = 50)
    private String ponto;

    @Column(length = 30)
    private String intensidade;

    @Column(columnDefinition = "TEXT")
    private String observacao;
}
