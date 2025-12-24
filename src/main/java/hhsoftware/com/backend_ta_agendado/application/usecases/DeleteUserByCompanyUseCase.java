package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;

@Service
public class DeleteUserByCompanyUseCase {
    private final UserRepository userRepository;

    public DeleteUserByCompanyUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void execute(String companyId, String userId) {
        var user = userRepository.findByIdAndCompanies_Id(userId, companyId)
                .orElseThrow(() -> new NotFoundException("Usuário não encontrado"));

        userRepository.deleteById(user.getId());
    }

}
