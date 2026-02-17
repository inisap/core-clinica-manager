package br.com.clinica.core.domain.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@AllArgsConstructor
@Builder
@Data
public class Paciente {

    private UUID id;

    @JsonProperty("tenant_id")
    private UUID tenantId;
    private String nome;
    private String cpf;
    private String rg;

    @JsonProperty("data_nascimento")
    private LocalDate dataNascimento;

    private String sexo;
    private String telefone;
    private String email;

    private boolean ativo;
}
