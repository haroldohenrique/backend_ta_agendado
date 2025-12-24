package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.CompanyCreateDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.CompanyResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.mappers.CompanyMapper;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.DuplicateResourceException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.CompanyRepository;

@Service
public class CreateCompanyUseCase {
    private final CompanyRepository repository;
    private final CompanyMapper mapper;

    public CreateCompanyUseCase(CompanyRepository repository, CompanyMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public CompanyResponseDTO execute(CompanyCreateDTO dto) {
        if (repository.existsByEmail(dto.getEmail())) {
            throw new DuplicateResourceException("Já existe uma company com esse email: " + dto.getEmail());
        }

        if (repository.existsByCpf(dto.getCpf())) {
            throw new DuplicateResourceException("Já existe uma company usando esse cpf");
        }

        var company = mapper.toEntity(dto);
        var savedCompany = repository.save(company);

        return mapper.toResponse(savedCompany);
    }
}
