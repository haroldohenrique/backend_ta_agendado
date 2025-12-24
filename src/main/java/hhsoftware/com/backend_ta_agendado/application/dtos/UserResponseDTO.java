package hhsoftware.com.backend_ta_agendado.application.dtos;

import java.util.List;

import hhsoftware.com.backend_ta_agendado.domain.entities.CompanyEntity;
import hhsoftware.com.backend_ta_agendado.domain.entities.UserEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponseDTO {
    private String name;
    private String id;
    private String telephone;
    private String email;
    private List<String> companyIds;

    public UserResponseDTO(UserEntity entity) {
        this.id = entity.getId();
        this.name = entity.getName();
        this.telephone = entity.getTelephone();
        this.email = entity.getEmail();
        this.companyIds = entity.getCompanies()
                .stream()
                .map(CompanyEntity::getId)
                .toList();
    }
}
