package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;
import hhsoftware.com.backend_ta_agendado.domain.services.AgendamentoWhatsappNotificationService;
//usecase para testar o zapi

@Service
public class TesteZapiUseCase {

    private final AgendamentoWhatsappNotificationService agendamentoWhatsappNotificationService;
    private final AgendamentoRepository repository;

    public TesteZapiUseCase(AgendamentoWhatsappNotificationService agendamentoWhatsappNotificationService,
            AgendamentoRepository repository) {
        this.agendamentoWhatsappNotificationService = agendamentoWhatsappNotificationService;
        this.repository = repository;
    }

    public String execute(String telefone, String nome, String agendamentoId) {

        var agendamento = repository.findById(agendamentoId)
                .orElseThrow(() -> new NotFoundException("Não encontrado o agendamento"));

        agendamentoWhatsappNotificationService.enviarMensagemAgendamentoCriado(telefone, nome, agendamento);

        return "deu certo";

    }
}
