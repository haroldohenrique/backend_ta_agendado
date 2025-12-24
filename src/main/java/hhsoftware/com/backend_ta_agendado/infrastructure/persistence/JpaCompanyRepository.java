package hhsoftware.com.backend_ta_agendado.infrastructure.persistence;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import hhsoftware.com.backend_ta_agendado.domain.entities.CompanyEntity;

@Repository
public interface JpaCompanyRepository extends JpaRepository<CompanyEntity, String> {
    boolean existsByEmail(String email);
    boolean existsByCpf(String cpf);
    Optional<CompanyEntity> findByEmail(String email);
}
