package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.mappers.AgendamentoMapper;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class ReadAgendamentoByUserUseCase {

    private final AgendamentoRepository agendamentoRepository;
    private final UserRepository userRepository;
    private final AgendamentoMapper mapper;

    public ReadAgendamentoByUserUseCase(AgendamentoRepository agendamentoRepository, UserRepository userRepository,
            AgendamentoMapper mapper) {
        this.agendamentoRepository = agendamentoRepository;
        this.userRepository = userRepository;
        this.mapper = mapper;
    }

    @Transactional
    public AgendamentoResponseDTO execute(String userId, String agendamentoId) {

        var user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        var agendamento = agendamentoRepository.findByIdAndUserEntityId(agendamentoId, user.getId())
                .orElseThrow(() -> new NotFoundException("Agendamento não encontrado"));

        return mapper.toResponse(agendamento);

    }
}
