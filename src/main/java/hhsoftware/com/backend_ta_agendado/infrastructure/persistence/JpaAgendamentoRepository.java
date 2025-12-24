package hhsoftware.com.backend_ta_agendado.infrastructure.persistence;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import hhsoftware.com.backend_ta_agendado.domain.entities.AgendamentoEntity;
import hhsoftware.com.backend_ta_agendado.domain.enums.AgendamentoStatus;

@Repository
public interface JpaAgendamentoRepository extends JpaRepository<AgendamentoEntity, String> {
    boolean existsByDateHourAndCompanyEntityIdAndStatusIn(
        LocalDateTime dateHour,
        String companyId,
        List<AgendamentoStatus> status);

    List<AgendamentoEntity> findAllByCompanyEntityId(String companyId);

    Optional<AgendamentoEntity> findByIdAndUserEntityId(String id, String userId);

    Optional<AgendamentoEntity> findByIdAndCompanyEntityId(String id, String companyId);

    void deleteByIdAndUserEntityId(String id, String userId);

    void deleteByIdAndCompanyEntityId(String id, String companyId);

    List<AgendamentoEntity> findAllByUserEntityId(String userId);
}