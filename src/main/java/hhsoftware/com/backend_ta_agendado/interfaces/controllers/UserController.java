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

import hhsoftware.com.backend_ta_agendado.application.dtos.CompanyResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.UserCreateDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.UserResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.UserUpdateDTO;
import hhsoftware.com.backend_ta_agendado.application.usecases.AttachUserToCompanyUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.CreateUserUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.DeleteUserByUserUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.DetachUserFromCompanyUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.ReadCompaniesByUserUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.ReadUserUseCase;
import hhsoftware.com.backend_ta_agendado.application.usecases.UpdateUserUseCase;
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
@RequestMapping("/users")
@RequiredArgsConstructor
@Tag(name = "User", description = "Informações do usuário")
public class UserController {

        private final CreateUserUseCase createUserUseCase;
        private final ReadUserUseCase readUserUseCase;
        private final ReadCompaniesByUserUseCase readCompaniesByUserUseCase;
        private final UpdateUserUseCase updateUserUseCase;
        private final DeleteUserByUserUseCase deleteUserByUserUseCase;
        private final AttachUserToCompanyUseCase attachUserToCompanyUseCase;
        private final DetachUserFromCompanyUseCase detachUserFromCompanyUseCase;

        @PostMapping("/register")
        @Operation(summary = "Criação de usuário no banco", description = "Essa função registra um usuário no banco de dados")
        @ApiResponses({
                        @ApiResponse(responseCode = "201", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponseDTO.class))),
                        @ApiResponse(responseCode="400", description="Dados inválidos"),
                        @ApiResponse(responseCode = "409", description = "Duplicate resource.")
        })
        public ResponseEntity<UserResponseDTO> register(@Valid @RequestBody UserCreateDTO dto) {
                var user = this.createUserUseCase.execute(dto);
                return ResponseEntity.status(HttpStatus.CREATED).body(user);
        }

        @GetMapping("/me")
        @PreAuthorize("hasRole('USER')")
        @Operation(summary = "Perfil do usuário logado", description = "Essa função mostra o perfil do usuário logado")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponseDTO.class))),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
                        @ApiResponse(responseCode = "404", description = "User not found.")
        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<UserResponseDTO> readMyUser(Authentication auth) {
                var userId = (String) auth.getPrincipal();
                return ResponseEntity.ok(readUserUseCase.execute(userId));
        }

        @PutMapping("/me")
        @PreAuthorize("hasRole('USER')")
        @Operation(summary = "Altera o perfil do usuário logado", description = "Essa função faz o update em um usuário logado")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", content = @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponseDTO.class))),
                        @ApiResponse(responseCode="400", description="Dados inválidos"),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
                        @ApiResponse(responseCode = "404", description = "User not found."),
                        @ApiResponse(responseCode = "409", description = "Duplicate resource.")
        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<UserResponseDTO> updateMyProfile(@Valid @RequestBody UserUpdateDTO dto,
                        Authentication auth) {
                String userId = (String) auth.getPrincipal();

                var updatedUser = this.updateUserUseCase.execute(userId, dto);

                return ResponseEntity.ok(updatedUser);
        }

        @DeleteMapping("/me")
        @PreAuthorize("hasRole('USER')")
        @Operation(summary = "Deleta o perfil do usuário logado", description = "Essa função deleta o perfil do usuário logado")
        @ApiResponses({
                        @ApiResponse(responseCode = "204", description = "Usuário deletado"),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
                        @ApiResponse(responseCode = "404", description = "User not found")
        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<Object> deleteByUser(Authentication auth) {
                this.deleteUserByUserUseCase.execute((String) auth.getPrincipal());
                return ResponseEntity.noContent().build();
        }

        @GetMapping("/me/companies")
        @PreAuthorize("hasRole('USER')")
        @Operation(summary = "Todas as empresas vinculadas", description = "Essa função retorna todas as empresas vinculadas ao usuário logado")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", content = {
                                        @Content(array = @ArraySchema(schema = @Schema(implementation = CompanyResponseDTO.class)))
                        }),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
                        @ApiResponse(responseCode = "404", description = "User not found")
        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<List<CompanyResponseDTO>> getCompanies(Authentication auth) {
                return ResponseEntity.ok(this.readCompaniesByUserUseCase.execute((String) auth.getPrincipal()));
        }

        @PostMapping("/me/companies/{companyId}")
        @PreAuthorize("hasRole('USER')")
        @Operation(summary = "Vincula o usuário na empresa", description = "Essa função vincula um usuário logado a uma empresa")
        @ApiResponses({
                        @ApiResponse(responseCode = "200", content = {
                                        @Content(mediaType = "application/json", schema = @Schema(implementation = UserResponseDTO.class))
                        }),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
                        @ApiResponse(responseCode = "404", description = "User or company not found")
        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<UserResponseDTO> vincularEmpresa(Authentication auth, @PathVariable String companyId) {
                var response = this.attachUserToCompanyUseCase.execute((String) auth.getPrincipal(), companyId);
                return ResponseEntity.ok(response);
        }

        @DeleteMapping("/me/companies/{companyId}")
        @PreAuthorize("hasRole('USER')")
        @Operation(summary = "Desvincula o usuário da empresa", description = "Essa função desvincula o usuário logado de uma empresa")
        @ApiResponses({
                        @ApiResponse(responseCode = "204", description = "Usuário desvinculado com sucesso"),
                        @ApiResponse(responseCode = "401", description = "Não autenticado (token ausente/inválido)"),
                        @ApiResponse(responseCode = "403", description = "Sem permissão (role inválida)"),
                        @ApiResponse(responseCode = "404", description = "User or company not found")
        })
        @SecurityRequirement(name = "jwt_auth")
        public ResponseEntity<Object> desvincularEmpresa(Authentication auth, @PathVariable String companyId) {
                detachUserFromCompanyUseCase.execute((String) auth.getPrincipal(), companyId);
                return ResponseEntity.noContent().build();
        }

}
