package br.com.clinica.core.adapter.rest.controller;

import br.com.clinica.core.adapters.in.rest.AtendimentoApi;
import br.com.clinica.core.adapters.in.rest.dto.CreateAtendimentoRequest;
import br.com.clinica.core.adapters.in.rest.dto.PageAtendimentoResponse;
import br.com.clinica.core.application.tenant.TenantContextHolder;
import br.com.clinica.core.application.usecase.BuscarAtendimentosUseCase;
import br.com.clinica.core.application.usecase.CreateConsultaUseCase;
import br.com.clinica.core.application.usecase.command.BuscarAtendimentosCommand;
import br.com.clinica.core.application.usecase.command.CreateConsultaCommand;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
public class AtendimentoController implements AtendimentoApi {

    private final BuscarAtendimentosUseCase atendimentoService;
    private final CreateConsultaUseCase createConsultaUseCase;

    public AtendimentoController(BuscarAtendimentosUseCase atendimentoService,
                                 CreateConsultaUseCase createConsultaUseCase){
     this.atendimentoService = atendimentoService;
     this.createConsultaUseCase = createConsultaUseCase;
    }
    @Override
    @PreAuthorize("hasAuthority('RECEPCAO') or hasAuthority('PROFISSIONAL')")
    public ResponseEntity<PageAtendimentoResponse> atendimentosGet(
            LocalDateTime dataInicio,
            LocalDateTime dataFim,
            UUID profissionalId,
            Integer page,
            Integer size,
            String sort
    ) {

        // Valores default (caso não venham)
        int pageNumber = page != null ? page : 0;
        int pageSize = size != null ? size : 10;

        UUID tenantId = TenantContextHolder.getTenantId();

        var command = new BuscarAtendimentosCommand(
                tenantId,
                pageNumber,
                pageSize,
                sort,
                dataInicio,
                dataFim,
                profissionalId
        );


        PageAtendimentoResponse response =
                atendimentoService.execute(command);

        return ResponseEntity.ok(response);
    }

    @Override
    @PreAuthorize("hasAuthority('RECEPCAO')")
    public ResponseEntity<Void> atendimentosPost(CreateAtendimentoRequest request) {

        UUID tenantId = TenantContextHolder.getTenantId();

        CreateConsultaCommand command = new CreateConsultaCommand(
                tenantId,
                request.getPacienteId(),
                request.getProfissionalId(),
                request.getDataHora()
        );

        createConsultaUseCase.execute(command);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
//
//    @Override
//    public ResponseEntity<Void> atendimentosIdCancelarPost(UUID id) {
//        atendimentoService.cancelar(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    /**
//     * Converte sort="campo,asc" em Sort
//     */
//    private Sort parseSort(String sort) {
//        if (sort == null || sort.isBlank()) {
//            return Sort.by(Sort.Direction.ASC, "dataHoraInicio");
//        }
//
//        String[] parts = sort.split(",");
//        String property = parts[0];
//        Sort.Direction direction =
//                parts.length > 1 && parts[1].equalsIgnoreCase("desc")
//                        ? Sort.Direction.DESC
//                        : Sort.Direction.ASC;
//
//        return Sort.by(direction, property);
//    }
}


