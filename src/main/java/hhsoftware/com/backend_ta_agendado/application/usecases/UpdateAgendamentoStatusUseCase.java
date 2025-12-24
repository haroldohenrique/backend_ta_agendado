package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.mappers.AgendamentoMapper;
import hhsoftware.com.backend_ta_agendado.domain.enums.AgendamentoStatus;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;
import jakarta.transaction.Transactional;

@Service
public class UpdateAgendamentoStatusUseCase {
    private final AgendamentoRepository agendamentoRepository;
    private final AgendamentoMapper mapper;

    public UpdateAgendamentoStatusUseCase(AgendamentoRepository agendamentoRepository, AgendamentoMapper mapper) {
        this.agendamentoRepository = agendamentoRepository;
        this.mapper = mapper;
    }

    @Transactional
    public AgendamentoResponseDTO execute(String callerId, String role, String agendamentoId,
            AgendamentoStatus newStatus) {

        var agendamento = agendamentoRepository.findById(agendamentoId)
                .orElseThrow(() -> new NotFoundException("Agendamento não encontrado."));

        //domínio controla as regras
        agendamento.changeStatus(newStatus, callerId, role);

        var saved = agendamentoRepository.save(agendamento);

        return mapper.toResponse(saved);
    }
}
