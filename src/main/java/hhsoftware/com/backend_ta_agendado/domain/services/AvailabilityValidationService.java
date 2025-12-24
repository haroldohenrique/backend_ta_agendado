package hhsoftware.com.backend_ta_agendado.domain.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.domain.enums.AgendamentoStatus;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.HorarioOcupadoException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;

@Service
public class AvailabilityValidationService {

    private final AgendamentoRepository repository;

    public AvailabilityValidationService(AgendamentoRepository repository) {
        this.repository = repository;
    }

    public void validate(LocalDateTime date, String companyId) {
        var busy = List.of(
                AgendamentoStatus.PENDING,
                AgendamentoStatus.CONFIRMED,
                AgendamentoStatus.NO_SHOW,
                AgendamentoStatus.UNAVAILABLE);

        if (repository.existsByDateHourAndCompanyEntityIdAndStatusIn(date, companyId, busy)) {
            throw new HorarioOcupadoException("Horário já está ocupado.");
        }
    }
}
