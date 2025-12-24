package hhsoftware.com.backend_ta_agendado.interfaces.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoCreateDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoUpdateDTO;
import hhsoftware.com.backend_ta_agendado.application.usecases.CreateAgendamentoByCompanyUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.DeleteAgendamentoByCompanyUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.ReadAgendamentosByCompanyUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.UpdateAgendamentoByCompanyUseCase;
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
@RequestMapping("/company")
@RequiredArgsConstructor
@Tag(name = "Agendamentos - Company", description = "Informações de agendamentos - Company")
public class AgendamentoCompanyController {

        private final CreateAgendamentoByCompanyUseCase createAgendamentoByCompanyUseCase;
        private final ReadAgendamentosByCompanyUseCase readAgendamentosByCompanyUseCase;
        private final UpdateAgendamentoByCompanyUseCase updateAgendamentoByCompanyUseCase;
        private final DeleteAgendamentoByCompanyUseCase deleteAgendamentoByCompanyUseCase;

        @PostMapping("/agendamento")
        @PreAuthorize("hasRole('COMPANY')")
        @Operation(summary = "Criação de agendamento por company", description = "Essa função registra um agendamento por company autenticada")
        @ApiResponses({
                        @ApiResponse(responseCode = "201", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AgendamentoResponseDTO.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
                        @ApiResponse(responseCode = "404", description = "User not found"),
                        @ApiResponse(responseCode = "409", description = "Horário já está ocupado")
        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<AgendamentoResponseDTO> createByCompany(@Valid @RequestBody AgendamentoCreateDTO dto,
                        Authentication auth) {
                var companyId = (String) auth.getPrincipal();
                return ResponseEntity.status(HttpStatus.CREATED)
                                .body(this.createAgendamentoByCompanyUseCase.execute(dto, companyId));

        }

        @GetMapping("/me/agendamentos")
        @PreAuthorize("hasRole('COMPANY')")
        @Operation(summary = "Agendamentos da company", description = "Essa função retorna todos os agendamentos da empresa.")
        @ApiResponses({ @ApiResponse(responseCode = "200", content = {
                        @Content(array = @ArraySchema(schema = @Schema(implementation = AgendamentoResponseDTO.class))) }),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<List<AgendamentoResponseDTO>> readAllByCompany(Authentication auth) {
                return ResponseEntity.ok(this.readAgendamentosByCompanyUseCase.execute((String) auth.getPrincipal()));

        }

        @PutMapping("/agendamentos/{agendamentoId}")
        @PreAuthorize("hasRole('COMPANY')")
        @Operation(summary = "Altera agendamento por company", description = "Essa função altera o agendamento do usuário pela company autenticada.")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AgendamentoResponseDTO.class))),
                        @ApiResponse(responseCode = "400", description = "Dados inválidos"),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
                        @ApiResponse(responseCode = "404", description = "Agendamento or company not found"),
                        @ApiResponse(responseCode = "409", description = "Horário já está ocupado.")

        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<AgendamentoResponseDTO> updateByCompany(Authentication auth,
                        @Valid @RequestBody AgendamentoUpdateDTO dto, @PathVariable String agendamentoId) {
                String companyId = (String) auth.getPrincipal();
                return ResponseEntity.ok(this.updateAgendamentoByCompanyUseCase.execute(dto, companyId, agendamentoId));
        }

        @DeleteMapping("/agendamentos/{agendamentoId}")
        @PreAuthorize("hasRole('COMPANY')")
        @Operation(summary = "Deleta agendamento por empresa", description = "Essa função deleta o agendamento do usuário pela empresa autenticada.")
        @ApiResponses({
                        @ApiResponse(responseCode = "204", description = "Agendamento deletado"),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
                        @ApiResponse(responseCode = "404", description = "Agendamento not found")

        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<Object> deleteByCompany(Authentication auth, @PathVariable String agendamentoId) {
                String companyId = (String) auth.getPrincipal();
                this.deleteAgendamentoByCompanyUseCase.execute(companyId, agendamentoId);
                return ResponseEntity.noContent().build();
        }

}
