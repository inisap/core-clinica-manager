package br.com.clinica.core.application.usecase;

import br.com.clinica.core.application.usecase.command.CreateConsultaCommand;
import br.com.clinica.core.domain.repository.ConsultaRepository;
import br.com.clinica.core.infrastructure.persistence.entity.ConsultaEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.UUID;

@Component
public class CreateConsultaUseCase {

    private final ConsultaRepository repository;

    public CreateConsultaUseCase(ConsultaRepository repository) {
        this.repository = repository;
    }

    public UUID execute(CreateConsultaCommand command) {


        //validando se paciente esta cadastrado para a clinica



        //validando se profissional esta cadastrado para clinica


        //criando agendamento de consulta

        ConsultaEntity entity = new ConsultaEntity();
        entity.setTenantId(command.tenantId());
        entity.setPacienteId(command.pacienteId());
        entity.setProfissionalId(command.profissionalId());
        entity.setDataHora(command.dataHora());

        var resp = repository.save(entity);

        return resp.getId();
    }
}
