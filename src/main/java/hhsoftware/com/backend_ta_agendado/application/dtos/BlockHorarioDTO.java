package hhsoftware.com.backend_ta_agendado.application.dtos;

import java.time.LocalDateTime;

public record BlockHorarioDTO(LocalDateTime dateHour, String motivo) {
    
}
