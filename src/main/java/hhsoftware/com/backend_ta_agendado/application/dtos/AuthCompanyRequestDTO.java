package hhsoftware.com.backend_ta_agendado.application.dtos;

import org.hibernate.validator.constraints.Length;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import lombok.Data;

@Data
public class AuthCompanyRequestDTO {
    @Email(message = "O campo [email] deve conter um e-mail válido.")
    @Schema(example = "email@email.com", requiredMode = Schema.RequiredMode.REQUIRED)
    private String email;

    @Length(min = 6, max = 100, message = "O campo [password] deve conter entre 6 e 100 digitos")
    @Schema(example = "123456789", requiredMode = Schema.RequiredMode.REQUIRED)
    private String password;
}
