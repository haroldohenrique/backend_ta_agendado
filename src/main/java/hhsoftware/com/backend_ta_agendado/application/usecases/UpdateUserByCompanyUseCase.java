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
public class UpdateUserByCompanyUseCase {
    private final UserRepository repository;

    public UpdateUserByCompanyUseCase(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
    }

    @Transactional
    public UserResponseDTO execute(String companyId, String userId, UserUpdateDTO dto) {
        var user = this.repository.findByIdAndCompanies_Id(userId, companyId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado."));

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
