package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;
import jakarta.transaction.Transactional;

@Service
public class DeleteAgendamentoByCompanyUseCase {
    private final AgendamentoRepository repository;

    public DeleteAgendamentoByCompanyUseCase(AgendamentoRepository repository){
        this.repository = repository;
    }

    @Transactional
    public void execute(String companyId, String agendamentoId){
        var agendamento = this.repository.findByIdAndCompanyEntityId(agendamentoId, companyId)
        .orElseThrow(()-> new NotFoundException("Agendamento não encontrado."));

        repository.deleteByIdAndCompanyEntityId(agendamento.getId(), agendamento.getCompanyEntity().getId());
    }
}
