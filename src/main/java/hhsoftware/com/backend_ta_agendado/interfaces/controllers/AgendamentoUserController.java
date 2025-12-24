package hhsoftware.com.backend_ta_agendado.interfaces.controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoCreateDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoDisponivelDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoUpdateDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.TesteZapiDTO;
import hhsoftware.com.backend_ta_agendado.application.usecases.CreateAgendamentoByUserUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.ReadAgendamentoByUserUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.ReadAgendamentosByUserUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.ReadAgendamentosDisponiveisByUserUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.TesteZapiUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.UpdateAgendamentoByUserUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Tag(name = "Agendamentos - User", description = "Informações de agendamentos - User")
public class AgendamentoUserController {

        private final CreateAgendamentoByUserUseCase createAgendamentoByUserUseCase;
        private final ReadAgendamentosByUserUseCase readAgendamentosByUserUseCase;
        private final UpdateAgendamentoByUserUseCase updateAgendamentoByUserUseCase;
        private final ReadAgendamentoByUserUseCase readAgendamentoByUserUseCase;
        private final ReadAgendamentosDisponiveisByUserUseCase readAgendamentosDisponiveisByUserUseCase;
        private final TesteZapiUseCase testeZapiUseCase;

        @PostMapping("/agendamento")
        @PreAuthorize("hasRole('USER')")
        @Operation(summary = "Criação de agendamento por usuário", description = "Essa função registra um agendamento por usuário autenticado")
        @ApiResponses({
                        @ApiResponse(responseCode = "201", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AgendamentoResponseDTO.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
                        @ApiResponse(responseCode = "404", description = "User not found"),
                        @ApiResponse(responseCode = "409", description = "Horário já está ocupado")
        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<AgendamentoResponseDTO> createByUser(@Valid @RequestBody AgendamentoCreateDTO dto,
                        Authentication auth) {
                var userId = (String) auth.getPrincipal();
                return ResponseEntity.status(HttpStatus.CREATED)
                                .body(this.createAgendamentoByUserUseCase.execute(dto, userId));
        }

        @GetMapping("/agendamentos/me/{agendamentoId}")
        @PreAuthorize("hasRole('USER')")
        @Operation(summary = "Agendamento específico", description = "Essa função retorna somente um agendamento do usuário autenticado com base no id do agendamento")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AgendamentoResponseDTO.class))),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
                        @ApiResponse(responseCode = "404", description = "User or scheduling not found")
        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<AgendamentoResponseDTO> readOneAgendamento(Authentication auth,
                        @PathVariable String agendamentoId) {
                return ResponseEntity.ok(
                                this.readAgendamentoByUserUseCase.execute((String) auth.getPrincipal(), agendamentoId));
        }

        @GetMapping("/agendamentos/me")
        @PreAuthorize("hasRole('USER')")
        @Operation(summary = "Agendamentos do usuário", description = "Essa função retorna todos os agendamentos do usuário.")
        @ApiResponses({ @ApiResponse(responseCode = "200", content = {
                        @Content(array = @ArraySchema(schema = @Schema(implementation = AgendamentoResponseDTO.class))) }),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)") })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<List<AgendamentoResponseDTO>> readAllByUser(Authentication auth) {
                String userId = (String) auth.getPrincipal();
                return ResponseEntity.ok(this.readAgendamentosByUserUseCase.execute(userId));
        }

        @GetMapping("/agendamentos/available/{companyId}")
        @PreAuthorize("hasRole('USER')")
        @Operation(summary = "Agendamentos disponíveis", description = "Essa função retorna os horários disponíveis de determinada empresa")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AgendamentoDisponivelDTO.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
                        @ApiResponse(responseCode = "404", description = "User or company not found")
        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<List<AgendamentoDisponivelDTO>> readAllHorariosDisponiveis(
                        Authentication auth,
                        @PathVariable String companyId,
                        @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) @RequestParam LocalDate date) {
                String userId = (String) auth.getPrincipal();
                return ResponseEntity.ok(readAgendamentosDisponiveisByUserUseCase.execute(userId, companyId, date));
        }

        @PutMapping("/agendamentos/me/{agendamentoId}")
        @PreAuthorize("hasRole('USER')")
        @Operation(summary = "Altera agendamento por usuário", description = "Essa função altera o agendamento do usuário autenticado.")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AgendamentoResponseDTO.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
                        @ApiResponse(responseCode = "404", description = "Agendamento, user or company not found"),
                        @ApiResponse(responseCode = "409", description = "Horário já está ocupado.")

        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<AgendamentoResponseDTO> updateByUser(Authentication auth,
                        @Valid @RequestBody AgendamentoUpdateDTO dto, @PathVariable String agendamentoId) {
                String userId = (String) auth.getPrincipal();
                return ResponseEntity.ok(this.updateAgendamentoByUserUseCase.execute(dto, userId, agendamentoId));

        }

        @PostMapping("/testezapi")
        public ResponseEntity<String> testeZapi(@RequestBody TesteZapiDTO dto) {
                String mensagemSucesso = testeZapiUseCase.execute(dto.getTelefone(), dto.getNome(),
                                dto.getAgendamentoId());
                return ResponseEntity.ok().body(mensagemSucesso);
        }
}
