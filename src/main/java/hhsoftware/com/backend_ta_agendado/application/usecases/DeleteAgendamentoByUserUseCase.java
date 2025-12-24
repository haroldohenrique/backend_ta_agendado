package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;
import jakarta.transaction.Transactional;

@Service
public class DeleteAgendamentoByUserUseCase {
    private final AgendamentoRepository repository;

    public DeleteAgendamentoByUserUseCase(AgendamentoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public void execute(String userId, String agendamentoId) {
        var agendamento = repository.findByIdAndUserEntityId(agendamentoId, userId)
                .orElseThrow(() -> new NotFoundException("Agendamento não encontrado para este usuário."));

                
        repository.deleteByIdAndUserEntityId(agendamento.getId(), agendamento.getUserEntity().getId());

    }
}
