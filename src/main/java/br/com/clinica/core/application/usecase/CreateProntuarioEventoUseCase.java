package br.com.clinica.core.application.usecase;

import br.com.clinica.core.application.usecase.command.CreateProntuarioEventoCommand;
import br.com.clinica.core.domain.repository.ProntuarioEventoRepository;
import br.com.clinica.core.infrastructure.persistence.entity.ProntuarioEventoEntity;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CreateProntuarioEventoUseCase {

    private final ProntuarioEventoRepository repository;

    public CreateProntuarioEventoUseCase(ProntuarioEventoRepository repository) {
        this.repository = repository;
    }

    public UUID execute(CreateProntuarioEventoCommand command) {

        ProntuarioEventoEntity entity = new ProntuarioEventoEntity();
        entity.setTenantId(command.tenantId());
        entity.setPacienteId(command.pacienteId());
        entity.setProfissionalId(command.profissionalId());
        entity.setConsultaId(command.consultaId());
        entity.setTipoEvento(command.tipoEvento());
        entity.setResumo(command.resumo());
        entity.setDadosJson(command.dadosJson());

        var resp = repository.save(entity);

        return resp.getId();
    }
}
