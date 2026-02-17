package br.com.clinica.core.application.usecase;

import br.com.clinica.core.application.usecase.command.UpdateProntuarioEventoCommand;
import br.com.clinica.core.domain.repository.ProntuarioEventoRepository;
import br.com.clinica.core.infrastructure.persistence.entity.ProntuarioEventoEntity;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class UpdateProntuarioEventoUseCase {

    private final ProntuarioEventoRepository repository;

    public UpdateProntuarioEventoUseCase(ProntuarioEventoRepository repository) {
        this.repository = repository;
    }

    public void execute(UpdateProntuarioEventoCommand command) {

        Optional<ProntuarioEventoEntity> atual = repository.findById(command.id());

        if(atual.isEmpty()){
            throw new IllegalArgumentException();
        }

        ProntuarioEventoEntity entity = new ProntuarioEventoEntity();
        entity.setId(command.id());
        entity.setTenantId(atual.get().getTenantId());
        entity.setResumo(command.resumo().isBlank() ? atual.get().getResumo() : command.resumo());
        entity.setResumo(command.dadosJson().isBlank() ? atual.get().getDadosJson() : command.dadosJson());

        repository.save(entity);
    }
}
