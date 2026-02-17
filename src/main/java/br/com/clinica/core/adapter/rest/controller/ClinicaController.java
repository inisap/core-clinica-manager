//package br.com.clinica.core.adapter.rest.controller;
//
//import br.com.clinica.core.adapters.in.rest.ClinicaApi;
//import br.com.clinica.core.adapters.in.rest.dto.CreateClinicaRequest;
//import br.com.clinica.core.adapters.in.rest.dto.UpdateClinicaRequest;
//import br.com.clinica.core.application.tenant.TenantContextHolder;
//import br.com.clinica.core.application.usecase.CreateTenantUseCase;
//import br.com.clinica.core.application.usecase.UpdateTenantUseCase;
//import br.com.clinica.core.application.usecase.command.CreateTenantCommand;
//import br.com.clinica.core.application.usecase.command.UpdateTenantCommand;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.net.URI;
//import java.util.UUID;
//
//@RestController
//public class ClinicaController implements ClinicaApi {
//
//    private final CreateTenantUseCase createTenantUseCase;
//    private final UpdateTenantUseCase updateTenantUseCase;
//
//    public ClinicaController(
//            CreateTenantUseCase createTenantUseCase,
//            UpdateTenantUseCase updateTenantUseCase
//    ) {
//        this.createTenantUseCase = createTenantUseCase;
//        this.updateTenantUseCase = updateTenantUseCase;
//    }
//
//    @Override
//    public ResponseEntity<Void> clinicaGet() {
//        // GET da clínica atual (tenant logado)
//        UUID tenantId = TenantContextHolder.getTenantId();
//        // por enquanto apenas valida o tenant
//        return ResponseEntity.ok().build();
//    }
//
//    @Override
//    public ResponseEntity<Void> clinicaPost(CreateClinicaRequest request) {
//
//        UUID tenantId = createTenantUseCase.execute(
//                new CreateTenantCommand(
//                        request.getNome(),
//                        request.getTipo()
//                )
//        );
//
//        return ResponseEntity
//                .created(URI.create("/clinica"))
//                .build();
//    }
//
//    @Override
//    public ResponseEntity<Void> clinicaPut(UpdateClinicaRequest request) {
//
//        UUID tenantId = TenantContextHolder.getTenantId();
//
//        updateTenantUseCase.execute(
//                new UpdateTenantCommand(
//                        tenantId,
//                        request.getNome()
//                )
//        );
//
//        return ResponseEntity.ok().build();
//    }
//}
