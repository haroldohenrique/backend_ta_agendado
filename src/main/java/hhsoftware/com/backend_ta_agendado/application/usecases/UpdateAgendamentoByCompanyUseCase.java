package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoUpdateDTO;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;
import hhsoftware.com.backend_ta_agendado.domain.repositories.CompanyRepository;
import hhsoftware.com.backend_ta_agendado.domain.services.AvailabilityValidationService;
import jakarta.transaction.Transactional;

@Service
public class UpdateAgendamentoByCompanyUseCase {
    private final AgendamentoRepository repository;
    private final CompanyRepository companyRepository;
    private final AvailabilityValidationService availabilityValidationService;

    public UpdateAgendamentoByCompanyUseCase(AgendamentoRepository repository, CompanyRepository companyRepository,
            AvailabilityValidationService availabilityValidationService) {
        this.repository = repository;
        this.companyRepository = companyRepository;
        this.availabilityValidationService = availabilityValidationService;
    }

    @Transactional
    public AgendamentoResponseDTO execute(AgendamentoUpdateDTO dto, String companyId, String agendamentoId) {
        companyRepository.findById(companyId)
                .orElseThrow(() -> new NotFoundException("Empresa não encontrada."));

        var agendamento = repository.findByIdAndCompanyEntityId(agendamentoId, companyId)
                .orElseThrow(() -> new NotFoundException("Agendamento não encontrado."));

        availabilityValidationService.validate(dto.getDateHour(), companyId);

        agendamento.setDateHour(dto.getDateHour());

        var updatedAgendamento = repository.save(agendamento);

        return new AgendamentoResponseDTO(updatedAgendamento);
    }
}
