package br.com.clinica.core.application.usecase;


import br.com.clinica.core.application.usecase.command.UpdateProfissionalCommand;
import br.com.clinica.core.domain.repository.ProfissionalRepository;
import br.com.clinica.core.infrastructure.persistence.entity.ProfissionalEntity;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UpdateProfissionalUseCase {

    private final ProfissionalRepository repository;

    public UpdateProfissionalUseCase(ProfissionalRepository repository) {
        this.repository = repository;
    }

    public void execute(UpdateProfissionalCommand command) {

        //busca se Profissional ja esta cadastrado na Clinica
        Optional<ProfissionalEntity> atualOptional = repository
                .findByTenantIdAndRegistroProfissional(command.tenantId(), command.registroProfissional());

        ProfissionalEntity atualizado = new ProfissionalEntity();

        atualOptional.ifPresent(profissionalEntity -> atualizado.setId(profissionalEntity.getId()));

        atualizado.setTenantId(command.tenantId());
        atualizado.setUsuarioId(command.usuarioId());
        atualizado.setNome(command.nome());
        atualizado.setEspecialidade(command.especialidade());
        atualizado.setRegistroProfissional(command.registroProfissional());

        repository.save(atualizado);
    }
}
