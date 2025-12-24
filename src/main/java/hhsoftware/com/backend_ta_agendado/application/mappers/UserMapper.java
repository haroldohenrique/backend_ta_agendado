package hhsoftware.com.backend_ta_agendado.application.mappers;

import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import hhsoftware.com.backend_ta_agendado.application.dtos.UserCreateDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.UserResponseDTO;
import hhsoftware.com.backend_ta_agendado.domain.entities.CompanyEntity;
import hhsoftware.com.backend_ta_agendado.domain.entities.UserEntity;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class UserMapper {
    private final PasswordEncoder passwordEncoder;

    public UserEntity toEntity(UserCreateDTO dto) {

        var password = passwordEncoder.encode(dto.getPassword());

        return UserEntity.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .password(password)
                .telephone(dto.getTelephone())
                .build();

    }

    public UserResponseDTO toResponse(UserEntity entity) {
        return UserResponseDTO.builder()
                .id(entity.getId())
                .name(entity.getName())
                .email(entity.getEmail())
                .telephone(entity.getTelephone())
                .companyIds(entity.getCompanies().stream()
                        .map(CompanyEntity::getId).collect(Collectors.toList()))
                .build();
    }

}
