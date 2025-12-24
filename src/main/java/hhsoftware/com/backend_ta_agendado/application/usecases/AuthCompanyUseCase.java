package hhsoftware.com.backend_ta_agendado.application.usecases;

import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import hhsoftware.com.backend_ta_agendado.application.dtos.AuthCompanyRequestDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.AuthCompanyResponseDTO;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.InvalidCredentialsException;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.CompanyRepository;

@Service
public class AuthCompanyUseCase {

    private final String jwtSecret;

    private final CompanyRepository repository;

    private final PasswordEncoder passwordEncoder;

    public AuthCompanyUseCase(@Value("${JWT_SECRET}") String jwtSecret, CompanyRepository repository,
            PasswordEncoder passwordEncoder) {
        this.jwtSecret = jwtSecret;
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public AuthCompanyResponseDTO execute(AuthCompanyRequestDTO authCompanyRequestDTO) throws InvalidCredentialsException  {
        
        var company = this.repository.findByEmail(authCompanyRequestDTO.getEmail())
                .orElseThrow(() -> new NotFoundException("Email ou senha incorretos."));

        var passwordMatches = passwordEncoder.matches(authCompanyRequestDTO.getPassword(), company.getPassword());
        if (!passwordMatches) {
            throw new InvalidCredentialsException("Email ou senha incorretos.");
        }

        var roles = Arrays.asList("COMPANY");
        // se a senha for igual, gere o token ->

        Algorithm algorithm = Algorithm.HMAC256(jwtSecret);
        Instant expiresIn = Instant.now().plus(Duration.ofHours(2));
        var token = JWT.create().withIssuer("ta_agendado_company")
                .withClaim("roles", roles)
                .withSubject(company.getId().toString())
                .withExpiresAt(expiresIn)
                .sign(algorithm);

        return AuthCompanyResponseDTO.builder()
                .access_token(token)
                .expiresIn(expiresIn.toEpochMilli())
                .roles(roles)
                .build();
    }
}
