package hhsoftware.com.backend_ta_agendado.interfaces.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import hhsoftware.com.backend_ta_agendado.application.dtos.AuthCompanyRequestDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.AuthCompanyResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.usecases.AuthCompanyUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/company")
@RequiredArgsConstructor
@Tag(name = "Autenticar - Company", description = "Autenticação da company")
public class AuthCompanyController {

    private final AuthCompanyUseCase authCompanyUseCase;

    @PostMapping("/login")
    @Operation(summary = "Autentica company", description = "Essa função faz o login da company no sistema e retorna um token autenticado")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = AuthCompanyResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)")
    })
    public ResponseEntity<AuthCompanyResponseDTO> login(@RequestBody AuthCompanyRequestDTO authCompanyRequestDTO) {
        var token = this.authCompanyUseCase.execute(authCompanyRequestDTO);
        return ResponseEntity.ok(token);
    }
}
