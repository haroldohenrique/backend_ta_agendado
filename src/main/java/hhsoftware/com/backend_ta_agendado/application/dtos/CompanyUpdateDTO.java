package hhsoftware.com.backend_ta_agendado.application.dtos;

import org.hibernate.validator.constraints.Length;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class CompanyUpdateDTO {

    @Schema(example = "empresa beltrano", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String name;

    @Pattern(
        regexp = "^$|^\\+55\\s?(\\d{2})\\s?9?\\d{4}-?\\d{4}$",
        message = "O campo [telephone] deve estar no formato +55 XX XXXXX-XXXX ou +55 XX XXXX-XXXX"
    )
    @Schema(example = "11999999999", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String telephone;

    @Pattern(
        regexp = "^$|^\\d{11}$",
        message = "O campo [cpf] deve conter exatos 11 digitos."
    )
    @Schema(example = "11345883994", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String cpf;

    @Email(message = "O campo [email] deve conter um e-mail válido.")
    @Schema(example = "empresabeltrano@gmail.com", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String email;

    @Length(min = 6, max = 100, message = "O campo [password] deve conter entre 6 e 100 digitos")
    @Schema(example = "passwordteste", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String password;

    @Schema(example = "rua canadá, 579, bairro passagem, tubarão sc", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String address;

    @Schema(example = "false", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private Boolean isActive;

    @Schema(example = "true", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private Boolean billingStatus;
}
