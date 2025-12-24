package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.UserResponseDTO;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.CompanyRepository;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class AttachUserToCompanyUseCase {
    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;

    public AttachUserToCompanyUseCase(UserRepository userRepository, CompanyRepository companyRepository) {
        this.userRepository = userRepository;
        this.companyRepository = companyRepository;
    }

    @Transactional
    public UserResponseDTO execute(String userId, String companyId) {

        var user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        var company = companyRepository.findById(companyId)
                .orElseThrow(() -> new NotFoundException("Company não encontrada."));


        //evitar cadastrar de novo na mesma empresa  
        boolean alreadyAttached = user.getCompanies().stream()
                .anyMatch(c -> c.getId().equals(companyId));

        if (!alreadyAttached) {
            user.getCompanies().add(company);
        }

        var saved = userRepository.save(user);

        return new UserResponseDTO(saved);

    }

}
