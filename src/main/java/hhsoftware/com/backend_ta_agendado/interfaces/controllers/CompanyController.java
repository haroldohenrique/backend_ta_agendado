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

import hhsoftware.com.backend_ta_agendado.application.dtos.CompanyCreateDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.CompanyResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.CompanyUpdateDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.UserResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.UserUpdateDTO;
import hhsoftware.com.backend_ta_agendado.application.usecases.CreateCompanyUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.DeleteCompanyUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.DeleteUserByCompanyUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.ReadCompanyUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.ReadUserByCompanyUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.ReadUsersByCompanyUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.UpdateCompanyUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.UpdateUserByCompanyUseCase;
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
@Tag(name = "Company", description = "Informações da empresa")
public class CompanyController {

    private final CreateCompanyUseCase createCompanyUseCase;

    private final ReadCompanyUseCase readCompanyUseCase;

    private final UpdateCompanyUseCase updateCompanyUseCase;

    private final DeleteCompanyUseCase deleteCompanyUseCase;

    private final DeleteUserByCompanyUseCase deleteUserByCompanyUseCase;

    private final ReadUsersByCompanyUseCase readUsersByCompanyUseCase;

    private final UpdateUserByCompanyUseCase updateUserByCompanyUseCase;

    private final ReadUserByCompanyUseCase readUserByCompanyUseCase;

    @PostMapping("/register")
    @Operation(summary = "Cadastra a empresa", description = "Essa função faz o cadastro da empresa")
    @ApiResponses({
            @ApiResponse(responseCode = "201", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CompanyResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "409", description = "Duplicate resource.")
    })
    public ResponseEntity<CompanyResponseDTO> create(@Valid @RequestBody CompanyCreateDTO dto) {
        var companyCreated = this.createCompanyUseCase.execute(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(companyCreated);

    }

    @PreAuthorize("hasRole('COMPANY')")
    @GetMapping("/me")
    @Operation(summary = "Retorna o perfil da empresa logada", description = "Essa função retorna a empresa logada")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CompanyResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
            @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
            @ApiResponse(responseCode = "404", description = "User not found.")
    })
    @SecurityRequirement(name = "jwt_auth")
    public ResponseEntity<CompanyResponseDTO> read(Authentication auth) {
        var companyId = (String) auth.getPrincipal();
        return ResponseEntity.ok(this.readCompanyUseCase.execute(companyId));
    }

    @PreAuthorize("hasRole('COMPANY')")
    @PutMapping("/me")
    @Operation(summary = "Update da empresa logada", description = "Essa função atualiza o perfil da empresa logada")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = CompanyResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
            @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
            @ApiResponse(responseCode = "404", description = "User not found."),
            @ApiResponse(responseCode = "409", description = "Duplicate resource.")
    })
    @SecurityRequirement(name = "jwt_auth")
    public ResponseEntity<CompanyResponseDTO> update(Authentication auth, @Valid @RequestBody CompanyUpdateDTO dto) {
        var companyId = (String) auth.getPrincipal();
        return ResponseEntity.ok(this.updateCompanyUseCase.execute(companyId, dto));
    }

    @PreAuthorize("hasRole('COMPANY')")
    @DeleteMapping("/me")
    @Operation(summary = "Deleta a empresa logada", description = "Essa função deleta a empresa logada")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Empresa deletada"),
            @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
            @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
            @ApiResponse(responseCode = "404", description = "User not found")
    })
    @SecurityRequirement(name = "jwt_auth")
    public ResponseEntity<Object> delete(Authentication auth) {
        var companyId = (String) auth.getPrincipal();
        deleteCompanyUseCase.execute(companyId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("users/{id}")
    @PreAuthorize("hasRole('COMPANY')")
    @Operation(summary = "Empresa mostra o usuário dela", description = "Essa função faz uma busca de um perfil de usuário em sua empresa")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponseDTO.class))),
            @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
            @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
            @ApiResponse(responseCode = "404", description = "User not found.")
    })
    @SecurityRequirement(name = "jwt_auth")
    public ResponseEntity<UserResponseDTO> getUser(@PathVariable String id, Authentication auth) {
        var companyId = (String) auth.getPrincipal();
        return ResponseEntity.ok(readUserByCompanyUseCase.execute(companyId, id));
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('COMPANY')")
    @Operation(summary = "Lista de usuários da empresa", description = "Essa função retorna uma lista de usuários da empresa")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = {
                    @Content(array = @ArraySchema(schema = @Schema(implementation = UserResponseDTO.class)))
            }),
            @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
            @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)")
    })
    @SecurityRequirement(name = "jwt_auth")
    public ResponseEntity<List<UserResponseDTO>> getUsers(Authentication auth) {
        String companyId = (String) auth.getPrincipal();
        return ResponseEntity.ok(
                readUsersByCompanyUseCase.execute(companyId));
    }

    @PutMapping("/users/{id}")
    @PreAuthorize("hasRole('COMPANY')")
    @Operation(summary = "Empresa altera o usuário dela", description = "Essa função faz o update em um usuário da empresa")
    @ApiResponses({
            @ApiResponse(responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponseDTO.class))),
            @ApiResponse(responseCode = "400", description = "Dados inválidos"),
            @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
            @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
            @ApiResponse(responseCode = "404", description = "Company not found."),
            @ApiResponse(responseCode = "409", description = "Duplicate resource.")
    })
    @SecurityRequirement(name = "jwt_auth")
    public ResponseEntity<UserResponseDTO> updateByCompany(@Valid @RequestBody UserUpdateDTO dto,
            Authentication auth,
            @PathVariable String id) {
        var companyId = (String) auth.getPrincipal();
        return ResponseEntity.ok(this.updateUserByCompanyUseCase.execute(companyId, id, dto));
    }

    @DeleteMapping("/users/{userId}")
    @PreAuthorize("hasRole('COMPANY')")
    @Operation(summary = "Empresa deleta usuário dela", description = "Essa função deleta o usuário vinculado a empresa")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Empresa deletada"),
            @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
            @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
            @ApiResponse(responseCode = "404", description = "Company not found")
    })
    public ResponseEntity<Object> deleteUserByCompany(Authentication auth, @PathVariable String userId) {
        deleteUserByCompanyUseCase.execute((String) auth.getPrincipal(), userId);
        return ResponseEntity.noContent().build();
    }

}
