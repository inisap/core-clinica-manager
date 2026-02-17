package br.com.clinica.core.adapter.rest.controller;

import br.com.clinica.core.adapters.in.rest.PacienteApi;
import br.com.clinica.core.adapters.in.rest.dto.CreateUpdatePacienteRequest;
import br.com.clinica.core.adapters.in.rest.dto.CreateUpdatePacienteResponse;
import br.com.clinica.core.adapters.in.rest.dto.PacienteResponse;
import br.com.clinica.core.application.tenant.TenantContextHolder;
import br.com.clinica.core.application.usecase.BuscaPacientesUseCase;
import br.com.clinica.core.application.usecase.CreatePacienteUseCase;
import br.com.clinica.core.application.usecase.command.ConsultaPacienteCommand;
import br.com.clinica.core.application.usecase.command.CreatePacienteCommand;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
public class PacienteController implements PacienteApi {

    private final CreatePacienteUseCase createPacienteUseCase;
    private final BuscaPacientesUseCase buscaPacientesUseCase;

    public PacienteController(
            CreatePacienteUseCase createPacienteUseCase,
            BuscaPacientesUseCase buscaPacientesUseCase
    ) {
        this.createPacienteUseCase = createPacienteUseCase;
        this.buscaPacientesUseCase = buscaPacientesUseCase;
    }

    @Override
    @PreAuthorize("hasAuthority('RECEPCAO')")
    public ResponseEntity<PacienteResponse> pacientesCpfGet(
            @Parameter(name = "cpf", description = "CPF do paciente (somente números)", required = true, in = ParameterIn.PATH) @PathVariable("cpf") String cpf
    ) {


        UUID tenantId = TenantContextHolder.getTenantId();

        var command = new ConsultaPacienteCommand(
                tenantId,
                cpf
        );

        return ResponseEntity.ok(buscaPacientesUseCase.execute(command));
    }

    @Override
    @PreAuthorize("hasAuthority('RECEPCAO')")
    public ResponseEntity<CreateUpdatePacienteResponse> pacientesPut(CreateUpdatePacienteRequest request) {

        UUID tenantId = TenantContextHolder.getTenantId();

        var command = new CreatePacienteCommand(
                tenantId,
                request.getNome(),
                request.getCpf(),
                request.getRg(),
                request.getDataNascimento(),
                request.getSexo(),
                request.getTelefone(),
                request.getEmail());

        return ResponseEntity.ok(createPacienteUseCase.execute(command));
    }
}
