package br.com.clinica.core.domain.model;

import java.util.UUID;

public class Profissional {

    private final UUID id;
    private final UUID tenantId;
    private final String nome;
    private final String especialidade;

    public Profissional(UUID id, UUID tenantId, String nome, String especialidade) {
        this.id = id;
        this.tenantId = tenantId;
        this.nome = nome;
        this.especialidade = especialidade;
    }

    public UUID getId() {
        return id;
    }

    public UUID getTenantId() {
        return tenantId;
    }

    public String getNome() {
        return nome;
    }

    public String getEspecialidade() {
        return especialidade;
    }
}
