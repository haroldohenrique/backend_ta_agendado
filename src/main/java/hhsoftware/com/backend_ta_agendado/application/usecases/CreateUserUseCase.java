package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.UserCreateDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.UserResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.mappers.UserMapper;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.DuplicateResourceException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class CreateUserUseCase {

    private final UserRepository repository;
    private final UserMapper mapper;

    public CreateUserUseCase(UserRepository repository, UserMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public UserResponseDTO execute(UserCreateDTO dto) {

        if (repository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Já existe um usuário com esse email: " + dto.getEmail());
        }

        if (repository.existsByTelephone(dto.getTelephone())) {
            throw new DuplicateResourceException("Já existe um usuário com esse telefone: " + dto.getTelephone());
        }

        var user = mapper.toEntity(dto);
        var savedUser = repository.save(user);

        return mapper.toResponse(savedUser);
    }
}
