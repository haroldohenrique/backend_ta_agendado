package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.CompanyResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.mappers.CompanyMapper;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.CompanyRepository;

@Service
public class ReadCompanyUseCase {
    private final CompanyRepository repository;
    private final CompanyMapper mapper;

    public ReadCompanyUseCase(CompanyRepository repository, CompanyMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public CompanyResponseDTO execute(String id) {
        var company = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Company não encontrada"));

        return mapper.toResponse(company);
    }
}
