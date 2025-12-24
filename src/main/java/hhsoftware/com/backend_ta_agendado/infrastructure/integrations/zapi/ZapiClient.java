package hhsoftware.com.backend_ta_agendado.infrastructure.integrations.zapi;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class ZapiClient {

    private static final Logger log = LoggerFactory.getLogger(ZapiClient.class);

    private final RestTemplate restTemplate;
    private final String baseUrl;
    private final String instanceId;
    private final String token;
    private final String clientToken;

    public ZapiClient(
            RestTemplateBuilder restTemplateBuilder,
            @Value("${zapi.base-url}") String baseUrl,
            @Value("${zapi.instance-id}") String instanceId,
            @Value("${zapi.token}") String token,
            @Value("${zapi.client-token}") String clientToken
    ) {
        this.restTemplate = restTemplateBuilder.build();
        this.baseUrl = baseUrl;
        this.instanceId = instanceId;
        this.token = token;
        this.clientToken = clientToken;
    }

    public void sendText(String phone, String message) {
        String url = String.format(
                "%s/instances/%s/token/%s/send-text",
                baseUrl, instanceId, token
        );

        ZapiTextRequest body = new ZapiTextRequest();
        body.setPhone(phone);
        body.setMessage(message);
        body.setDelayMessage(1);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Client-Token", clientToken);

        HttpEntity<ZapiTextRequest> entity = new HttpEntity<>(body, headers);

        try {
            ResponseEntity<ZapiTextResponse> response =
                    restTemplate.postForEntity(url, entity, ZapiTextResponse.class);

            if (response.getStatusCode().is2xxSuccessful()) {
                log.info("Mensagem WhatsApp enviada pela Z-API: {}", response.getBody());
            } else {
                log.warn("Falha ao enviar mensagem pela Z-API. Status: {}", response.getStatusCode());
            }
        } catch (RestClientException e) {
            // não quebra o fluxo de negócio – só loga
            log.error("Erro ao chamar Z-API para enviar mensagem WhatsApp", e);
        }
    }
}