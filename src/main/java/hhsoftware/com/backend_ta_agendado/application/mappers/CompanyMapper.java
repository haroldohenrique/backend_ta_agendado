package hhsoftware.com.backend_ta_agendado.application.mappers;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import hhsoftware.com.backend_ta_agendado.application.dtos.CompanyCreateDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.CompanyResponseDTO;
import hhsoftware.com.backend_ta_agendado.domain.entities.CompanyEntity;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class CompanyMapper {

    private final PasswordEncoder passwordEncoder;

    public CompanyEntity toEntity(CompanyCreateDTO dto) {

        var password = passwordEncoder.encode(dto.getPassword());

        return CompanyEntity.builder()
                .name(dto.getName())
                .cpf(dto.getCpf())
                .email(dto.getEmail())
                .password(password)
                .telephone(dto.getTelephone())
                .isActive(true)
                .billingStatus(true)
                .build();
    }

    public CompanyResponseDTO toResponse(CompanyEntity entity) {
        return CompanyResponseDTO.builder()
                .id(entity.getId())
                .email(entity.getEmail())
                .name(entity.getName())
                .telephone(entity.getTelephone())
                .isActive(entity.getIsActive())
                .build();
    }

    public List<CompanyResponseDTO> toResponseList(List<CompanyEntity> entities) {
        return entities.stream()
                .map(this::toResponse)
                .toList();
    }
}
