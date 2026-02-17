package br.com.clinica.core.application.usecase;

import br.com.clinica.core.domain.repository.ProntuarioEventoRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ListProntuariosUseCase {

    private final ProntuarioEventoRepository repository;

    public ListProntuariosUseCase(ProntuarioEventoRepository repository) {
        this.repository = repository;
    }

    public void execute(UUID tenantId) {
        repository.findAllByTenantId(tenantId);
    }
}
