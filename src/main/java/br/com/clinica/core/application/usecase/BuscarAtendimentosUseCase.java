package br.com.clinica.core.application.usecase;

import br.com.clinica.core.adapters.in.rest.dto.AtendimentoResponse;
import br.com.clinica.core.adapters.in.rest.dto.AtendimentoResponsePaciente;
import br.com.clinica.core.adapters.in.rest.dto.AtendimentoResponseProfissional;
import br.com.clinica.core.adapters.in.rest.dto.PageAtendimentoResponse;
import br.com.clinica.core.application.usecase.command.BuscarAtendimentosCommand;
import br.com.clinica.core.domain.repository.AtendimentoRepository;
import br.com.clinica.core.domain.repository.AtendimentoResumoProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BuscarAtendimentosUseCase {

    private static final int MAX_PAGE_SIZE = 100;

    private final AtendimentoRepository atendimentoRepository;

    public BuscarAtendimentosUseCase(AtendimentoRepository atendimentoRepository){
        this.atendimentoRepository = atendimentoRepository;
    }

    public PageAtendimentoResponse execute(BuscarAtendimentosCommand cmd) {

        int page = cmd.page() >= 0 ? cmd.page() : 0;
        int size = cmd.size() > 0 ? cmd.size() : 10;

        if (size > MAX_PAGE_SIZE) {
            throw new IllegalArgumentException("Tamanho máximo da página é " + MAX_PAGE_SIZE);
        }

        Pageable pageable = PageRequest.of(
                page,
                size,
                parseSort(cmd.sort())
        );

        Page<AtendimentoResumoProjection> pageResult =
                atendimentoRepository.buscarResumo(
                        cmd.tenantId(),
                        cmd.dataInicio(),
                        cmd.dataFim(),
                        cmd.profissionalId(),
                        pageable
                );

        List<AtendimentoResponse> content =
                pageResult.map(this::toResponse).getContent();

        PageAtendimentoResponse response = new PageAtendimentoResponse();
        response.setContent(content);
        response.setSize(pageResult.getSize());
        response.setTotalElements((int) pageResult.getTotalElements());
        response.setTotalPages(pageResult.getTotalPages());
        response.setFirst(pageResult.isFirst());
        response.setLast(pageResult.isLast());

        return response;
    }

    private Sort parseSort(String sort) {
        if (sort == null || sort.isBlank()) {
            return Sort.by(Sort.Direction.DESC, "dataHora");
        }

        String[] parts = sort.split(",");
        String property = parts[0];
        Sort.Direction direction =
                parts.length > 1 && parts[1].equalsIgnoreCase("asc")
                        ? Sort.Direction.ASC
                        : Sort.Direction.DESC;

        return Sort.by(direction, property);
    }

    private AtendimentoResponse toResponse(AtendimentoResumoProjection p) {
        AtendimentoResponse r = new AtendimentoResponse();

        //infos paciente
        AtendimentoResponsePaciente atendimentoResponsePaciente = new AtendimentoResponsePaciente();
        atendimentoResponsePaciente.setId(p.getPacienteId());
        atendimentoResponsePaciente.setNome(p.getPacienteNome());
        r.setPaciente(atendimentoResponsePaciente);

        //infos profissional
        AtendimentoResponseProfissional atendimentoResponseProfissional = new AtendimentoResponseProfissional();
        atendimentoResponseProfissional.setId(p.getProfissionalId());
        atendimentoResponseProfissional.setNome(p.getProfissionalNome());
        atendimentoResponseProfissional.setEspecialidade(p.getProfissionalEspecialidade());

        //infos atendimento
        r.setDataHora(p.getDataHora());
        r.setSituacao(AtendimentoResponse.SituacaoEnum.valueOf(p.getSituacao()));
        return r;
    }
}
