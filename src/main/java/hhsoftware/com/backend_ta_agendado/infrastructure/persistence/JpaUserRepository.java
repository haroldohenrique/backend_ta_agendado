package hhsoftware.com.backend_ta_agendado.infrastructure.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import hhsoftware.com.backend_ta_agendado.domain.entities.UserEntity;

@Repository
public interface JpaUserRepository extends JpaRepository<UserEntity, String> {
    boolean existsByEmail(String email);

    boolean existsByTelephone(String telephone);

    List<UserEntity> findByCompanies_Id(String companyId);
    
    Optional<UserEntity> findByIdAndCompanies_Id(String userId, String companyId);

    Optional<UserEntity> findByEmail(String email);
}
