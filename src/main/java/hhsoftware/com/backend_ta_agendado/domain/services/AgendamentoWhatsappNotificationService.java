package hhsoftware.com.backend_ta_agendado.domain.services;

import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.domain.entities.AgendamentoEntity;
import hhsoftware.com.backend_ta_agendado.infrastructure.integrations.zapi.ZapiClient;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AgendamentoWhatsappNotificationService {
    private final ZapiClient zapiClient;

    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy 'às' HH:mm");

    public void enviarMensagemAgendamentoCriado(String telefoneUsuario, String nomeUsuario,
            AgendamentoEntity agendamento) {
        if (telefoneUsuario == null || telefoneUsuario.isBlank()) {
            return; // sem telefone, não tenta enviar
        }

        // Garantir formato com DDI
        String phone = normalizarTelefone(telefoneUsuario);

        String dataFormatada = agendamento.getDateHour().format(formatter);

        String mensagem = String.format(
                "Olá %s! Recebemos seu pedido de agendamento para %s.\n\n" +
                        "Status atual: %s.\n\n" +
                        "Assim que a empresa confirmar, você receberá uma nova mensagem.",
                nomeUsuario,
                dataFormatada,
                agendamento.getStatus().name());

        zapiClient.sendText(phone, mensagem);
    }

    /**
     * Enviar mensagem quando o status do agendamento muda (ex: PENDING -> CONFIRMED
     * / CANCELED).
     */
    public void enviarMensagemStatusAtualizado(String telefoneUsuario, String nomeUsuario,
            AgendamentoEntity agendamento) {

        if (telefoneUsuario == null || telefoneUsuario.isBlank()) {
            return;
        }

        String phone = normalizarTelefone(telefoneUsuario);
        String dataFormatada = agendamento.getDateHour().format(formatter);

        String mensagem = String.format(
                "Olá %s! O status do seu agendamento para %s foi atualizado para: %s.",
                nomeUsuario,
                dataFormatada,
                agendamento.getStatus().name());

        zapiClient.sendText(phone, mensagem);
    }

    /**
     * Normaliza telefone para formato: 55 + DDD + número
     * Se já vier começando com 55, mantém.
     */
    private String normalizarTelefone(String telefone) {
        String digits = telefone.replaceAll("\\D", "");
        if (!digits.startsWith("55")) {
            digits = "55" + digits;
        }
        return digits;
    }
}
