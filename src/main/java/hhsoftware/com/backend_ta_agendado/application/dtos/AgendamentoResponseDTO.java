package hhsoftware.com.backend_ta_agendado.application.dtos;

import java.time.LocalDateTime;

import hhsoftware.com.backend_ta_agendado.domain.entities.AgendamentoEntity;
import hhsoftware.com.backend_ta_agendado.domain.enums.AgendamentoStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AgendamentoResponseDTO {
    private String id;
    private LocalDateTime dateHour;
    private String userId;
    private AgendamentoStatus status;
    private String companyId;

    public AgendamentoResponseDTO(AgendamentoEntity entity) {
        this.id = entity.getId();
        this.dateHour = entity.getDateHour();
        this.userId = entity.getUserEntity().getId();
        this.companyId = entity.getCompanyEntity().getId();
        this.status = entity.getStatus();
    }
}
