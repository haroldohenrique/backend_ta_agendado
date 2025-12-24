package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoUpdateDTO;
import hhsoftware.com.backend_ta_agendado.application.mappers.AgendamentoMapper;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;
import hhsoftware.com.backend_ta_agendado.domain.services.AvailabilityValidationService;
import jakarta.transaction.Transactional;

@Service
public class UpdateAgendamentoByUserUseCase {
    private final AgendamentoRepository repository;
    private final UserRepository userRepository;
    private final AvailabilityValidationService availabilityValidationService;
    private final AgendamentoMapper mapper;

    public UpdateAgendamentoByUserUseCase(AgendamentoRepository repository, UserRepository userRepository, AvailabilityValidationService availabilityValidationService, AgendamentoMapper mapper) {
        this.repository = repository;
        this.userRepository = userRepository;
        this.availabilityValidationService = availabilityValidationService;
        this.mapper = mapper;
    }

    @Transactional
    public AgendamentoResponseDTO execute(AgendamentoUpdateDTO dto, String userId, String agendamentoId) {
        var user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado."));

        var agendamento = repository.findByIdAndUserEntityId(agendamentoId, userId)
                .orElseThrow(() -> new NotFoundException("Agendamento não encontrado."));

        var company = user.getCompanies()
                .stream()
                .filter(c -> c.getId().equals(dto.getCompanyId()))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Usuário não pertence a esta empresa."));

        availabilityValidationService.validate(dto.getDateHour(), company.getId());

        agendamento.setDateHour(dto.getDateHour());

        var updatedAgendamento = repository.save(agendamento);

        return mapper.toResponse(updatedAgendamento);
    }
}
