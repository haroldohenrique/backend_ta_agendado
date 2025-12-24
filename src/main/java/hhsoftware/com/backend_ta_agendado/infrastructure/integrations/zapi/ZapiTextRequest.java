package hhsoftware.com.backend_ta_agendado.infrastructure.integrations.zapi;

import lombok.Data;

@Data
public class ZapiTextRequest {
    private String phone;
    private String message;


     /**
     * Opcional - delay de envio em segundos (1 a 15).
     */
    private Integer delayMessage;
}
