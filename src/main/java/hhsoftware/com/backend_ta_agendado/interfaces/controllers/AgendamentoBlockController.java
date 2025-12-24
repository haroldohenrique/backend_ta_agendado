package hhsoftware.com.backend_ta_agendado.interfaces.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hhsoftware.com.backend_ta_agendado.application.dtos.BlockHorarioDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.BlockHorarioResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.usecases.BlockHorarioUseCase;
import io.swagger.v3.oas.annotations.Operation;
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
@Tag(name = "Agendamentos - Bloqueio", description = "Informações de agendamentos - Bloqueio")
public class AgendamentoBlockController {

    private final BlockHorarioUseCase blockHorarioUseCase;

    @PostMapping("/agendamentos/bloqueios")
    @PreAuthorize("hasRole('COMPANY')")
    @Operation(summary = "Bloqueia horário", description = "Essa função faz o bloqueio de horários disponíveis.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", content = @Content(mediaType = "application/json", schema = @Schema(implementation = BlockHorarioResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
            @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
            @ApiResponse(responseCode = "404", description = "Company not found"),
            @ApiResponse(responseCode = "409", description = "Horário já está ocupado.")

    })
    @SecurityRequirement(name = "jwt_auth")
    public ResponseEntity<BlockHorarioResponseDTO> blockHorario(@Valid @RequestBody BlockHorarioDTO dto,
            Authentication auth) {
        var companyId = (String) auth.getPrincipal();
        return ResponseEntity.status(HttpStatus.CREATED).body(blockHorarioUseCase.execute(dto, companyId));
    }
}
