package hhsoftware.com.backend_ta_agendado.domain.repositories;

import java.util.List;
import java.util.Optional;

import hhsoftware.com.backend_ta_agendado.domain.entities.UserEntity;

public interface UserRepository {
    UserEntity save(UserEntity user);

    Optional<UserEntity> findById(String id);

    Optional<UserEntity> findByEmail(String email);

    List<UserEntity> findByCompanies_Id(String companyId);

    Optional<UserEntity> findByIdAndCompanies_Id(String userId, String companyId);

    List<UserEntity> findAll();

    void deleteById(String id);

    boolean existsByEmail(String email);

    boolean existsByTelephone(String telephone);
}
