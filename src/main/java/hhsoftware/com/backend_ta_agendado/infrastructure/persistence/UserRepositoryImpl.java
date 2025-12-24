package hhsoftware.com.backend_ta_agendado.infrastructure.persistence;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import hhsoftware.com.backend_ta_agendado.domain.entities.UserEntity;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;

@Repository
public class UserRepositoryImpl implements UserRepository {

    private final JpaUserRepository jpaRepository;

    public UserRepositoryImpl(JpaUserRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public UserEntity save(UserEntity user) {
        return jpaRepository.save(user);
    }

    @Override
    public List<UserEntity> findAll() {
        return jpaRepository.findAll();
    }

    @Override
    public Optional<UserEntity> findById(String id) {
        return jpaRepository.findById(id);
    }

    @Override
    public Optional<UserEntity> findByEmail(String email) {
        return jpaRepository.findByEmail(email);
    }


    @Override
    public List<UserEntity> findByCompanies_Id(String companyId) {
        return jpaRepository.findByCompanies_Id(companyId);
    }


    @Override
    public Optional<UserEntity> findByIdAndCompanies_Id(String userId, String companyId) {
        return jpaRepository.findByIdAndCompanies_Id(userId, companyId);
    }

    @Override
    public void deleteById(String id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaRepository.existsByEmail(email);
    }

    @Override
    public boolean existsByTelephone(String telephone){
        return jpaRepository.existsByTelephone(telephone);
    }
}
