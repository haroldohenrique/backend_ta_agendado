package hhsoftware.com.backend_ta_agendado.application.usecases;

import java.util.List;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoResponseDTO;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;
import jakarta.transaction.Transactional;

@Service
public class ReadAgendamentosByCompanyUseCase {

    private final AgendamentoRepository repository;

    public ReadAgendamentosByCompanyUseCase(AgendamentoRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public List<AgendamentoResponseDTO> execute(String companyId) {
        return this.repository.findAllByCompanyEntityId(companyId)
                .stream()
                .map(AgendamentoResponseDTO::new)
                .toList();
    }
}
