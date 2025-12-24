package hhsoftware.com.backend_ta_agendado.application.mappers;

import org.springframework.stereotype.Component;

import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoCreateDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoResponseDTO;
import hhsoftware.com.backend_ta_agendado.domain.entities.AgendamentoEntity;
import hhsoftware.com.backend_ta_agendado.domain.entities.CompanyEntity;
import hhsoftware.com.backend_ta_agendado.domain.entities.UserEntity;
import hhsoftware.com.backend_ta_agendado.domain.enums.AgendamentoStatus;

@Component
public class AgendamentoMapper {
    public AgendamentoEntity toEntity(AgendamentoCreateDTO dto, UserEntity userEntity, CompanyEntity companyEntity) {
        return AgendamentoEntity.builder()
                .dateHour(dto.getDateHour())
                .companyEntity(companyEntity)
                .userEntity(userEntity)
                .status(AgendamentoStatus.PENDING)
                .build();

    }

    public AgendamentoResponseDTO toResponse(AgendamentoEntity entity) {
        return AgendamentoResponseDTO.builder()
                .id(entity.getId())
                .status(entity.getStatus())
                .dateHour(entity.getDateHour())
                .userId(entity.getUserEntity() != null ? entity.getUserEntity().getId() : null)
                .companyId(entity.getCompanyEntity() != null ? entity.getCompanyEntity().getId() : null)
                .build();
    }

}
