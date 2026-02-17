package br.com.clinica.core.application.usecase;

import br.com.clinica.core.domain.repository.ConsultaRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CancelConsultaUseCase {

    private final ConsultaRepository consultaRepository;

    public CancelConsultaUseCase(ConsultaRepository consultaRepository) {
        this.consultaRepository = consultaRepository;
    }

    public void execute(UUID consultaId, UUID tenantId) {

        boolean exists = consultaRepository.existsByIdAndTenantId(
                consultaId,
                tenantId
        );

        if (!exists) {
            throw new IllegalStateException("Consulta não encontrada para o tenant informado");
        }

        consultaRepository.cancelarConsulta(consultaId, tenantId);
    }
}
