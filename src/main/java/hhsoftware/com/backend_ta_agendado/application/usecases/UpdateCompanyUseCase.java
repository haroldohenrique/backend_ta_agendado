package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.CompanyResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.CompanyUpdateDTO;
import hhsoftware.com.backend_ta_agendado.application.mappers.CompanyMapper;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.DuplicateResourceException;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.CompanyRepository;
import jakarta.transaction.Transactional;

@Service
public class UpdateCompanyUseCase {
    private final CompanyRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final CompanyMapper mapper;

    public UpdateCompanyUseCase(CompanyRepository repository, PasswordEncoder passwordEncoder, CompanyMapper mapper) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.mapper = mapper;
    }

    @Transactional
    public CompanyResponseDTO execute(String id, CompanyUpdateDTO dto) {
        var company = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Company não encontrada com o ID: " + id));
        if (dto.getName() != null && !dto.getName().isBlank()) {
            company.setName(dto.getName());
        }

        if (dto.getEmail() != null && !dto.getEmail().isBlank()&& !dto.getEmail().equals(company.getEmail())) {
            if (repository.existsByEmail(dto.getEmail())) {
                throw new DuplicateResourceException("Email já está em uso.");
            }
            company.setEmail(dto.getEmail());
        }

        if (dto.getCpf() != null && !dto.getCpf().isBlank()) {
            company.setCpf(dto.getCpf());
        }

        if (dto.getAddress() != null && !dto.getAddress().isBlank()) {
            company.setAddress(dto.getAddress());
        }

        if (dto.getTelephone() != null && !dto.getTelephone().isBlank()) {
            company.setTelephone(dto.getTelephone());
        }

        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            var password = passwordEncoder.encode(dto.getPassword());
            company.setPassword(password);
        }

        if (dto.getIsActive() != null) {
            company.setIsActive(dto.getIsActive());
        }

        if (dto.getBillingStatus() != null) {
            company.setBillingStatus(dto.getBillingStatus());
        }

        var savedCompany = repository.save(company);

        return mapper.toResponse(savedCompany);
    }
}
