package br.com.clinica.core.adapter.rest.controller;

import br.com.clinica.core.adapters.in.rest.ProfissionalApi;
import br.com.clinica.core.adapters.in.rest.dto.UpdateProfissionalRequest;
import br.com.clinica.core.application.usecase.CreateProfissionalUseCase;
import br.com.clinica.core.application.usecase.UpdateProfissionalUseCase;
import br.com.clinica.core.application.usecase.command.UpdateProfissionalCommand;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProfissionalController implements ProfissionalApi {

    private final CreateProfissionalUseCase createProfissionalUseCase;
    private final UpdateProfissionalUseCase updateProfissionalUseCase;

    public ProfissionalController(
            CreateProfissionalUseCase createProfissionalUseCase,
            UpdateProfissionalUseCase updateProfissionalUseCase
    ) {
        this.createProfissionalUseCase = createProfissionalUseCase;
        this.updateProfissionalUseCase = updateProfissionalUseCase;
    }

//    @Override
//    public ResponseEntity<Void> profissionaisGet(CreateProfissionalRequest request) {
//
//        UUID tenantId = TenantContextHolder.getTenantId();
//
//        UUID profissionalId = createProfissionalUseCase.execute(
//                new CreateProfissionalCommand(
//                        tenantId,
//                        request.getNome(),
//                        request.getEspecialidade()
//                )
//        );
//
//        return ResponseEntity
//                .created(URI.create("/profissionais/" + profissionalId))
//                .build();
//    }

    @Override
    @PreAuthorize("hasAuthority('ADM')")
    public ResponseEntity<Void> profissionaisPut(
            UpdateProfissionalRequest request
    ) {

        updateProfissionalUseCase.execute(
                new UpdateProfissionalCommand(
                        request.getTenantId(),
                        request.getUsuarioId(),
                        request.getNome(),
                        request.getEspecialidade(),
                        request.getRegistroProfissional()
                )
        );

        return ResponseEntity.ok().build();
    }
}
