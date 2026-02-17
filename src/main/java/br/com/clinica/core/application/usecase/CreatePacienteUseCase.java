package br.com.clinica.core.application.usecase;

import br.com.clinica.core.adapters.in.rest.dto.CreateUpdatePacienteResponse;
import br.com.clinica.core.adapters.in.rest.dto.PacienteResponse;
import br.com.clinica.core.application.usecase.command.CreatePacienteCommand;
import br.com.clinica.core.domain.repository.PacienteRepository;
import br.com.clinica.core.infrastructure.persistence.entity.PacienteEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class CreatePacienteUseCase {

    private final PacienteRepository repository;

    public CreatePacienteUseCase(PacienteRepository repository) {
        this.repository = repository;
    }

    public CreateUpdatePacienteResponse execute(CreatePacienteCommand command) {

        PacienteEntity paciente = new PacienteEntity();

        //verificando se paciente ja existe
        var pacienteExistente = repository.findByTenantIdAndCpf(command.tenantId(), command.cpf());

        if(pacienteExistente.isPresent()){
            paciente.setId(pacienteExistente.get().getId());
            paciente.setCriadoEm(pacienteExistente.get().getCriadoEm());
        }else{
            paciente.setCriadoEm(LocalDateTime.now());
        }

        paciente.setTenantId(command.tenantId());
        paciente.setNome(command.nome());
        paciente.setCpf(command.cpf());
        paciente.setRg(command.rg());
        paciente.setDataNascimento(command.dataNascimento());
        paciente.setSexo(command.sexo());
        paciente.setTelefone(command.telefone());
        paciente.setEmail(command.email());
        paciente.setAlteradoEm(LocalDateTime.now());
        paciente.setAtivo(true);

        var pacienteResp = repository.save(paciente);

        CreateUpdatePacienteResponse response = new CreateUpdatePacienteResponse();
        response.setId(pacienteResp.getId());
        response.setNome(pacienteResp.getNome());
        response.setCpf(pacienteResp.getCpf());
        response.setRg(pacienteResp.getRg());
        response.setDataNascimento(pacienteResp.getDataNascimento());
        response.setSexo(CreateUpdatePacienteResponse.SexoEnum.valueOf(pacienteResp.getSexo()));
        response.setTelefone(pacienteResp.getTelefone());
        response.setEmail(pacienteResp.getEmail());
        response.setCriadoEm(pacienteResp.getCriadoEm());
        response.setAlteradoEm(pacienteResp.getAlteradoEm());

        return response;
    }
}
