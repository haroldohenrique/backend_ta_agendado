package hhsoftware.com.backend_ta_agendado.domain.repositories;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import hhsoftware.com.backend_ta_agendado.domain.entities.AgendamentoEntity;
import hhsoftware.com.backend_ta_agendado.domain.enums.AgendamentoStatus;

//operações do banco
public interface AgendamentoRepository {
    AgendamentoEntity save(AgendamentoEntity agendamento);

    Optional<AgendamentoEntity> findById(String id);

    List<AgendamentoEntity> findAllByCompanyEntityId(String companyId);

    List<AgendamentoEntity> findAllByUserEntityId(String userId);

    Optional<AgendamentoEntity> findByIdAndUserEntityId(String id, String userId);

    Optional<AgendamentoEntity> findByIdAndCompanyEntityId(String id, String companyId);

    void deleteByIdAndUserEntityId(String id, String userId);

    void deleteByIdAndCompanyEntityId(String id, String companyId);

    List<AgendamentoEntity> findAll();

    boolean existsByDateHourAndCompanyEntityIdAndStatusIn(
            LocalDateTime dateHour,
            String companyId,
            List<AgendamentoStatus> status);
}
