package br.com.clinica.core.adapter.rest.controller;

import br.com.clinica.core.adapters.in.rest.ProntuarioApi;
import br.com.clinica.core.adapters.in.rest.dto.CreateProntuarioRequest;
import br.com.clinica.core.adapters.in.rest.dto.UpdateProntuarioRequest;
import br.com.clinica.core.application.tenant.TenantContextHolder;
import br.com.clinica.core.application.usecase.command.CreateProntuarioEventoCommand;
import br.com.clinica.core.application.usecase.CreateProntuarioEventoUseCase;
import br.com.clinica.core.application.usecase.ListProntuariosUseCase;
import br.com.clinica.core.application.usecase.command.UpdateProntuarioEventoCommand;
import br.com.clinica.core.application.usecase.UpdateProntuarioEventoUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.UUID;

@RestController
public class ProntuarioController implements ProntuarioApi {

    private final CreateProntuarioEventoUseCase createUseCase;
    private final UpdateProntuarioEventoUseCase updateUseCase;
    private final ListProntuariosUseCase listUseCase;

    public ProntuarioController(
            CreateProntuarioEventoUseCase createUseCase,
            UpdateProntuarioEventoUseCase updateUseCase,
            ListProntuariosUseCase listUseCase
    ) {
        this.createUseCase = createUseCase;
        this.updateUseCase = updateUseCase;
        this.listUseCase = listUseCase;
    }

    @Override
    public ResponseEntity<Void> prontuariosGet() {

        UUID tenantId = TenantContextHolder.getTenantId();

        listUseCase.execute(tenantId);

        return ResponseEntity.ok().build();
    }

    @Override
    public ResponseEntity<Void> prontuariosPost(CreateProntuarioRequest request) {

        UUID tenantId = TenantContextHolder.getTenantId();

        UUID prontuarioId = createUseCase.execute(
                new CreateProntuarioEventoCommand(
                        tenantId,
                        request.getPacienteId(),
                        request.getProfissionalId(),
                        request.getConsultaId(),
                        request.getTipoEvento(),
                        request.getResumo(),
                        request.getDescricao()
                )
        );

        return ResponseEntity
                .created(URI.create("/prontuarios/" + prontuarioId))
                .build();
    }

    @Override
    public ResponseEntity<Void> prontuariosIdPut(
            UUID id,
            UpdateProntuarioRequest request
    ) {

        UUID tenantId = TenantContextHolder.getTenantId();

        updateUseCase.execute(
                new UpdateProntuarioEventoCommand(
                        id,
                        tenantId,
                        request.getResumo(),
                        request.getDescricao()
                )
        );

        return ResponseEntity.ok().build();
    }
}
