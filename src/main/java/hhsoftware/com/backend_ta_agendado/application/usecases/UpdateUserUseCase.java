package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.UserResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.UserUpdateDTO;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.DuplicateResourceException;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class UpdateUserUseCase {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UpdateUserUseCase(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public UserResponseDTO execute(String id, UserUpdateDTO dto) {
        var user = this.repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado com o ID: " + id));

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            var password = passwordEncoder.encode(dto.getPassword());
            user.setPassword(password);
        }
        if (dto.getEmail() != null && !dto.getEmail().isBlank() && !dto.getEmail().equals(user.getEmail())) {
            if (repository.existsByEmail(dto.getEmail())) {
                throw new DuplicateResourceException("Email já está em uso.");
            }
            user.setEmail(dto.getEmail());
        }
        if (dto.getTelephone() != null && !dto.getTelephone().isBlank()) {
            user.setTelephone(dto.getTelephone());
        }

        var updatedUser = repository.save(user);
        return new UserResponseDTO(updatedUser);
    }
}
