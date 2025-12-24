package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoCreateDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.mappers.AgendamentoMapper;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;
import hhsoftware.com.backend_ta_agendado.domain.repositories.CompanyRepository;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;
import hhsoftware.com.backend_ta_agendado.domain.services.AvailabilityValidationService;
import jakarta.transaction.Transactional;

@Service
public class CreateAgendamentoByCompanyUseCase {
    private final AgendamentoRepository repository;
    private final AgendamentoMapper mapper;
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final AvailabilityValidationService availabilityValidationService;

    public CreateAgendamentoByCompanyUseCase(AgendamentoRepository repository, AgendamentoMapper mapper,
            CompanyRepository companyRepository, UserRepository userRepository,
            AvailabilityValidationService availabilityValidationService) {
        this.repository = repository;
        this.mapper = mapper;
        this.companyRepository = companyRepository;
        this.userRepository = userRepository;
        this.availabilityValidationService = availabilityValidationService;
    }

    @Transactional
    public AgendamentoResponseDTO execute(AgendamentoCreateDTO dto, String companyId) {

        var company = this.companyRepository.findById(companyId)
                .orElseThrow(() -> new NotFoundException("Empresa não encontrada"));

        var user = this.userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        availabilityValidationService.validate(dto.getDateHour(), companyId);

        var agendamento = mapper.toEntity(dto, user, company);
        var savedAgendamento = repository.save(agendamento);
        return mapper.toResponse(savedAgendamento);
    }
}
