package br.com.clinica.core.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tenant_addon")
@IdClass(TenantAddonId.class)
public class TenantAddonEntity {

    @Id
    @Column(name = "tenant_id")
    private java.util.UUID tenantId;

    @Id
    @Column(name = "addon_code")
    private String addonCode;

    private Boolean ativo;
}
