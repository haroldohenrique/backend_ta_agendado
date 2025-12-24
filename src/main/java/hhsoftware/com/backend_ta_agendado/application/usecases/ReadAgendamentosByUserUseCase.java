package hhsoftware.com.backend_ta_agendado.application.usecases;

import java.util.List;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoResponseDTO;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;
import jakarta.transaction.Transactional;

@Service
public class ReadAgendamentosByUserUseCase {
    private final AgendamentoRepository repository;

    public ReadAgendamentosByUserUseCase(AgendamentoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public List<AgendamentoResponseDTO> execute(String userId) {
        return repository.findAllByUserEntityId(userId)
                .stream()
                .map(AgendamentoResponseDTO::new)
                .toList();
    }
}
