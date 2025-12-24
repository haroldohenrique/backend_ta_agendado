package hhsoftware.com.backend_ta_agendado.application.dtos;

import java.time.LocalDateTime;

public record BlockHorarioResponseDTO(String id,
        LocalDateTime dateHour,
        String motivo,
        String message) {

}
