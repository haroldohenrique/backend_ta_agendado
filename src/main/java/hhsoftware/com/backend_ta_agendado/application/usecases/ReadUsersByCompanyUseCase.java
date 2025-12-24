package hhsoftware.com.backend_ta_agendado.application.usecases;

import java.util.List;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.UserResponseDTO;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;

@Service
public class ReadUsersByCompanyUseCase {
    private final UserRepository repository;

    public ReadUsersByCompanyUseCase(UserRepository repository) {
        this.repository = repository;
    }

    public List<UserResponseDTO> execute(String companyId) {
        return repository.findByCompanies_Id(companyId)
                .stream()
                .map(UserResponseDTO::new)
                .toList();
    }
}
