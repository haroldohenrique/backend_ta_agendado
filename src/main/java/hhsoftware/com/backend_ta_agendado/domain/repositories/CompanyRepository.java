package hhsoftware.com.backend_ta_agendado.domain.repositories;

import java.util.List;
import java.util.Optional;

import hhsoftware.com.backend_ta_agendado.domain.entities.CompanyEntity;

public interface CompanyRepository {
    CompanyEntity save(CompanyEntity company);
    Optional<CompanyEntity> findById(String id);
    Optional<CompanyEntity> findByEmail(String email);
    List<CompanyEntity> findAllById(List<String> ids);
    void deleteById(String id);
    boolean existsByEmail(String email);
    boolean existsByCpf(String cpf);

}