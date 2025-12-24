package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.UserResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.mappers.UserMapper;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;

@Service
public class ReadUserUseCase {
    private final UserRepository repository;
    private final UserMapper mapper;

    public ReadUserUseCase(UserRepository repository, UserMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public UserResponseDTO execute(String id) {
        var user = this.repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado."));

        return mapper.toResponse(user);
    }
}
