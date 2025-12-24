package hhsoftware.com.backend_ta_agendado.application.dtos;

import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AgendamentoUpdateDTO {

    @NotBlank(message = "companyId é obrigatório")
    @Schema(example = "1235-1548-1458-1422", requiredMode = Schema.RequiredMode.REQUIRED)
    private String companyId;

    @NotNull(message = "dateHour é obrigatório")
    @Schema(example = "2025-12-18T08:30:00", requiredMode = Schema.RequiredMode.REQUIRED)
    private LocalDateTime dateHour;
}
