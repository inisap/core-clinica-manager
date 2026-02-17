package br.com.clinica.core.application.usecase;


import br.com.clinica.core.application.usecase.command.CreateProfissionalCommand;
import br.com.clinica.core.domain.repository.ProfissionalRepository;
import br.com.clinica.core.infrastructure.persistence.entity.ProfissionalEntity;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CreateProfissionalUseCase {

    private final ProfissionalRepository repository;

    public CreateProfissionalUseCase(ProfissionalRepository repository) {
        this.repository = repository;
    }

    public UUID execute(CreateProfissionalCommand command) {

        ProfissionalEntity profissional = new ProfissionalEntity();
        profissional.setTenantId(command.tenantId());
        profissional.setNome(command.nome());
        profissional.setEspecialidade(command.especialidade());

        repository.save(profissional);

        return profissional.getId();
    }
}
