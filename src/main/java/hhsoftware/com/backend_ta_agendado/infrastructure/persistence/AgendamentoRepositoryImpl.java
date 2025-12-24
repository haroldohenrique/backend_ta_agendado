package hhsoftware.com.backend_ta_agendado.infrastructure.persistence;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import hhsoftware.com.backend_ta_agendado.domain.entities.AgendamentoEntity;
import hhsoftware.com.backend_ta_agendado.domain.enums.AgendamentoStatus;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;

@Repository
public class AgendamentoRepositoryImpl implements AgendamentoRepository {
    private final JpaAgendamentoRepository jpaRepository;

    public AgendamentoRepositoryImpl(JpaAgendamentoRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public AgendamentoEntity save(AgendamentoEntity agendamento) {
        return jpaRepository.save(agendamento);
    }

    @Override
    public Optional<AgendamentoEntity> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public List<AgendamentoEntity> findAllByCompanyEntityId(String companyId) {
        return jpaRepository.findAllByCompanyEntityId(companyId);
    }

    @Override
    public List<AgendamentoEntity> findAllByUserEntityId(String userId) {
        return jpaRepository.findAllByUserEntityId(userId);
    }

    @Override
    public Optional<AgendamentoEntity> findByIdAndUserEntityId(String id, String userId) {
        return jpaRepository.findByIdAndUserEntityId(id, userId);
    }

    @Override
    public Optional<AgendamentoEntity> findByIdAndCompanyEntityId(String id, String companyId) {
        return jpaRepository.findByIdAndCompanyEntityId(id, companyId);
    }

    @Override
    public List<AgendamentoEntity> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public void deleteByIdAndUserEntityId(String id, String userId) {
        jpaRepository.deleteByIdAndUserEntityId(id, userId);
    }

    @Override
    public void deleteByIdAndCompanyEntityId(String id, String companyId) {
        jpaRepository.deleteByIdAndCompanyEntityId(id, companyId);
    }

    @Override
    public boolean existsByDateHourAndCompanyEntityIdAndStatusIn(
            LocalDateTime dateHour, String companyId, List<AgendamentoStatus> status) {
        return jpaRepository.existsByDateHourAndCompanyEntityIdAndStatusIn(dateHour, companyId, status);
    }
}
