package br.com.clinica.core.infrastructure.persistence.entity;

import java.io.Serializable;
import java.util.UUID;

public class TenantAddonId implements Serializable {

    private UUID tenantId;
    private String addonCode;
}
