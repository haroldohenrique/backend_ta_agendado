package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.BlockHorarioDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.BlockHorarioResponseDTO;
import hhsoftware.com.backend_ta_agendado.domain.entities.AgendamentoEntity;
import hhsoftware.com.backend_ta_agendado.domain.enums.AgendamentoStatus;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;
import hhsoftware.com.backend_ta_agendado.domain.repositories.CompanyRepository;
import hhsoftware.com.backend_ta_agendado.domain.services.AvailabilityValidationService;
import jakarta.transaction.Transactional;

@Service
public class BlockHorarioUseCase {
    private final AgendamentoRepository agendamentoRepository;
    private final CompanyRepository companyRepository;
    private final AvailabilityValidationService availabilityValidationService;

    public BlockHorarioUseCase(AgendamentoRepository agendamentoRepository, CompanyRepository companyRepository,
            AvailabilityValidationService availabilityValidationService) {
        this.agendamentoRepository = agendamentoRepository;
        this.companyRepository = companyRepository;
        this.availabilityValidationService = availabilityValidationService;
    }

    @Transactional
    public BlockHorarioResponseDTO execute(BlockHorarioDTO dto, String companyId) {

        var company = companyRepository.findById(companyId)
                .orElseThrow(() -> new NotFoundException("Empresa não encontrada."));

        availabilityValidationService.validate(dto.dateHour(), companyId);

        var block = AgendamentoEntity.builder()
                .dateHour(dto.dateHour())
                .companyEntity(company)
                .userEntity(null)
                .status(AgendamentoStatus.UNAVAILABLE)
                .motivoBloqueio(dto.motivo())
                .build();

        var saved = agendamentoRepository.save(block);

        return new BlockHorarioResponseDTO(saved.getId(), saved.getDateHour(), saved.getMotivoBloqueio(), "Horário bloqueado com sucesso");

    }
}
