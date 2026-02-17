package br.com.clinica.core.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "avaliacao_nutricional")
public class AvaliacaoNutricionalEntity {

    @Id
    private UUID id;

    @Column(name = "tenant_id", nullable = false)
    private UUID tenantId;

    @Column(name = "prontuario_evento_id", nullable = false)
    private UUID prontuarioEventoId;

    private BigDecimal peso;
    private BigDecimal altura;
    private BigDecimal imc;

    @Column(name = "circ_abdominal")
    private BigDecimal circAbdominal;

    @Column(columnDefinition = "TEXT")
    private String observacoes;
}
