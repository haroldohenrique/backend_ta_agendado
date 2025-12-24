package hhsoftware.com.backend_ta_agendado.interfaces.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.usecases.UpdateAgendamentoStatusUseCase;
import hhsoftware.com.backend_ta_agendado.domain.enums.AgendamentoStatus;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/agendamentos")
@RequiredArgsConstructor
@Tag(name = "Agendamentos - Status", description = "Informações de agendamento - Status")
public class AgendamentoStatusController {

        private final UpdateAgendamentoStatusUseCase updateAgendamentoStatusUseCase;

        @PatchMapping("/{id}/status")
        @PreAuthorize("hasAnyRole('COMPANY','USER')")
        @Operation(summary = "Altera status de agendamento", description = "Essa função altera o status do agendamento pelo requisitor autenticado")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AgendamentoResponseDTO.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
                        @ApiResponse(responseCode = "404", description = "User not found"),
        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<AgendamentoResponseDTO> updateStatus(@PathVariable String id,
                        @RequestBody AgendamentoStatus status, Authentication auth) {

                // String role = auth.getAuthorities().stream()
                // .map(a -> a.getAuthority())
                // .findFirst()
                // .orElseThrow();

                String role = auth.getAuthorities().iterator().next().getAuthority();
                return ResponseEntity
                                .ok(updateAgendamentoStatusUseCase.execute((String) auth.getPrincipal(), role, id,
                                                status));
        }
}
