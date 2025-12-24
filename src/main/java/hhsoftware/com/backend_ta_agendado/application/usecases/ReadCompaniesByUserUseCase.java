package hhsoftware.com.backend_ta_agendado.application.usecases;

import java.util.List;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.application.dtos.CompanyResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.mappers.CompanyMapper;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class ReadCompaniesByUserUseCase {

    private final UserRepository userRepository;
    private final CompanyMapper companyMapper;

    public ReadCompaniesByUserUseCase(UserRepository userRepository, CompanyMapper companyMapper) {
        this.userRepository = userRepository;
        this.companyMapper = companyMapper;
    }

    @Transactional
    public List<CompanyResponseDTO> execute(String userId) {

        var user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        var companies = user.getCompanies();

        return companyMapper.toResponseList(companies);

    }
}
