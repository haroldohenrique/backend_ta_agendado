package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoCreateDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.mappers.AgendamentoMapper;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;
import hhsoftware.com.backend_ta_agendado.domain.services.AvailabilityValidationService;
import jakarta.transaction.Transactional;

@Service
public class CreateAgendamentoByUserUseCase {
    private final AgendamentoRepository repository;
    private final AgendamentoMapper mapper;
    private final UserRepository userRepository;
    private final AvailabilityValidationService availabilityValidationService;
    // private final AgendamentoWhatsappNotificationService agendamentoWhatsappNotificationUseCase;

    public CreateAgendamentoByUserUseCase(AgendamentoRepository repository, AgendamentoMapper mapper,
            UserRepository userRepository, AvailabilityValidationService availabilityValidationService) {
        this.repository = repository;
        this.mapper = mapper;
        this.userRepository = userRepository;
        this.availabilityValidationService = availabilityValidationService;
        // this.agendamentoWhatsappNotificationUseCase = agendamentoWhatsappNotificationUseCase;
    }

    @Transactional
    public AgendamentoResponseDTO execute(AgendamentoCreateDTO dto, String userId) {
        var user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado."));

        var company = user.getCompanies().stream()
                .filter(c -> c.getId().equals(dto.getCompanyId()))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Usuário não pertence a esta empresa."));

        availabilityValidationService.validate(dto.getDateHour(), company.getId());

        var agendamento = mapper.toEntity(dto, user, company);
        var savedAgendamento = repository.save(agendamento);

        // agendamentoWhatsappNotificationUseCase.enviarMensagemAgendamentoCriado(user.getTelephone(), user.getName(), savedAgendamento);


        return mapper.toResponse(savedAgendamento);
    }
}
