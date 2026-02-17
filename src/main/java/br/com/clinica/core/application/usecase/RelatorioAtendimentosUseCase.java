package br.com.clinica.core.application.usecase;

import br.com.clinica.core.domain.repository.ConsultaRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class RelatorioAtendimentosUseCase {

    private final ConsultaRepository repository;

    public RelatorioAtendimentosUseCase(ConsultaRepository repository) {
        this.repository = repository;
    }

    public long execute(UUID tenantId) {
        return repository.countByTenantId(tenantId);
    }
}
