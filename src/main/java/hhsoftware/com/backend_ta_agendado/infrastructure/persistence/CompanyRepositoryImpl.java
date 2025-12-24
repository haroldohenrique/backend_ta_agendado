package hhsoftware.com.backend_ta_agendado.infrastructure.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import hhsoftware.com.backend_ta_agendado.domain.entities.CompanyEntity;
import hhsoftware.com.backend_ta_agendado.domain.repositories.CompanyRepository;

@Repository
public class CompanyRepositoryImpl implements CompanyRepository {
    private final JpaCompanyRepository jpaRepository;

    public CompanyRepositoryImpl(JpaCompanyRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public CompanyEntity save(CompanyEntity company) {
        return jpaRepository.save(company);
    }

    @Override
    public List<CompanyEntity> findAllById(List<String> ids) {
        return jpaRepository.findAllById(ids);
    }


    @Override
    public boolean existsByCpf(String cpf) {
        return jpaRepository.existsByCpf(cpf);
    }

    @Override
    public Optional<CompanyEntity> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<CompanyEntity> findByEmail(String email) {
        return jpaRepository.findByEmail(email);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaRepository.existsByEmail(email);
    }
}
