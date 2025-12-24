package hhsoftware.com.backend_ta_agendado.application.usecases;

import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import hhsoftware.com.backend_ta_agendado.application.dtos.AuthUserRequestDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.AuthUserResponseDTO;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.InvalidCredentialsException;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;

@Service
public class AuthUserUseCase {
    private String jwtSecret;
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public AuthUserUseCase(@Value("${JWT_SECRET}") String jwtSecret, UserRepository repository,
            PasswordEncoder passwordEncoder) {
        this.jwtSecret = jwtSecret;
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthUserResponseDTO execute(AuthUserRequestDTO authUserRequestDTO) throws InvalidCredentialsException {
        var user = this.repository.findByEmail(authUserRequestDTO.getEmail())
                .orElseThrow(() -> new NotFoundException("Email ou senha incorretos."));

        var passwordMatches = passwordEncoder.matches(authUserRequestDTO.getPassword(), user.getPassword());

        if (!passwordMatches) {
            throw new InvalidCredentialsException("Email ou senha incorretos.");
        }

        var roles = Arrays.asList("USER");

        Algorithm algorithm = Algorithm.HMAC256(jwtSecret);
        Instant expiresIn = Instant.now().plus(Duration.ofHours(2));
        var token = JWT.create().withIssuer("ta_agendado_user")
                .withClaim("roles", roles)
                .withSubject(user.getId().toString())
                .withExpiresAt(expiresIn)
                .sign(algorithm);
        return AuthUserResponseDTO.builder()
                .access_token(token)
                .expiresIn(expiresIn.toEpochMilli())
                .roles(roles)
                .build();
    }
}
