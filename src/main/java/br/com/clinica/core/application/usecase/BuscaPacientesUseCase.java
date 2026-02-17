package br.com.clinica.core.application.usecase;

import br.com.clinica.core.adapters.in.rest.dto.PacienteResponse;
import br.com.clinica.core.application.usecase.command.ConsultaPacienteCommand;
import br.com.clinica.core.domain.exception.PacientenNaoEncontradoException;
import br.com.clinica.core.domain.model.Paciente;
import br.com.clinica.core.domain.repository.PacienteRepository;
import org.springframework.stereotype.Component;

@Component
public class BuscaPacientesUseCase {

    private final PacienteRepository pacienteRepository;

    public BuscaPacientesUseCase(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public PacienteResponse execute(ConsultaPacienteCommand command) {

        var optionalEntity = pacienteRepository.findByTenantIdAndCpf(command.tenantId(), command.cpf());

        if(optionalEntity.isEmpty()){
            throw new PacientenNaoEncontradoException();
        }
        var entity = optionalEntity.get();

        PacienteResponse pacienteResponse = new PacienteResponse();
        pacienteResponse.setId(entity.getId());
        pacienteResponse.setNome(entity.getNome());
        pacienteResponse.setCpf(entity.getCpf());
        pacienteResponse.setRg(entity.getRg());
        pacienteResponse.setDataNascimento(entity.getDataNascimento());
        pacienteResponse.setSexo(PacienteResponse.SexoEnum.valueOf(entity.getSexo()));
        pacienteResponse.setTelefone(entity.getTelefone());
        pacienteResponse.setEmail(entity.getEmail());

        return pacienteResponse;
    }
}
