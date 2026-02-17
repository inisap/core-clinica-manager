package br.com.clinica.core.infrastructure.persistence.entity;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "odontograma_item")
public class OdontogramaItemEntity {

    @Id
    private UUID id;

    @Column(name = "tenant_id", nullable = false)
    private UUID tenantId;

    @Column(name = "prontuario_evento_id", nullable = false)
    private UUID prontuarioEventoId;

    @Column(length = 5)
    private String dente;

    @Column(length = 10)
    private String face;

    @Column(length = 80)
    private String procedimento;

    @Column(length = 30)
    private String status;
}
