package hhsoftware.com.backend_ta_agendado.application.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CompanyResponseDTO {
     private String id;
     private String name;
     private String email;
     private String telephone;
     private Boolean isActive;
}
