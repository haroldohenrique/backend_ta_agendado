package hhsoftware.com.backend_ta_agendado.application.usecases;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoDisponivelDTO;
import hhsoftware.com.backend_ta_agendado.domain.enums.AgendamentoStatus;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;

import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class ReadAgendamentosDisponiveisByUserUseCase {
    private final AgendamentoRepository agendamentoRepository;
    private final UserRepository userRepository;

    public ReadAgendamentosDisponiveisByUserUseCase(
            AgendamentoRepository agendamentoRepository,
            UserRepository userRepository) {
        this.agendamentoRepository = agendamentoRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public List<AgendamentoDisponivelDTO> execute(String userId, String companyId, LocalDate date) {

        userRepository.findByIdAndCompanies_Id(userId, companyId)
                .orElseThrow(() -> new NotFoundException("Usuário ou empresa não encontrado"));

        LocalDateTime start = date.atTime(LocalTime.of(8, 0));
        LocalDateTime end = date.atTime(LocalTime.of(18, 0));
        int stepMinutes = 30;

        List<AgendamentoStatus> blockingStatuses = List.of(
                AgendamentoStatus.UNAVAILABLE,
                AgendamentoStatus.PENDING,
                AgendamentoStatus.CONFIRMED);

        List<AgendamentoDisponivelDTO> available = new ArrayList<>();

        for (LocalDateTime slot = start; slot.isBefore(end); slot = slot.plusMinutes(stepMinutes)) {
            boolean occupied = agendamentoRepository.existsByDateHourAndCompanyEntityIdAndStatusIn(
                    slot, companyId, blockingStatuses);

            if (!occupied) {
                available.add(new AgendamentoDisponivelDTO(slot));
            }
        }

        return available;
    }
}