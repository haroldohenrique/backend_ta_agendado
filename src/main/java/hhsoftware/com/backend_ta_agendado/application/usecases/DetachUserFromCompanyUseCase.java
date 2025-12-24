package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.CompanyRepository;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class DetachUserFromCompanyUseCase {

    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;

    public DetachUserFromCompanyUseCase(UserRepository userRepository, CompanyRepository companyRepository) {
        this.userRepository = userRepository;
        this.companyRepository = companyRepository;
    }

    @Transactional
    public void execute(String userId, String companyId) {

        var user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        var company = companyRepository.findById(companyId)
                .orElseThrow(() -> new NotFoundException("Company não encontrada"));

        user.getCompanies().removeIf(c -> c.getId().equals(company.getId()));

        userRepository.save(user);

    }
}
