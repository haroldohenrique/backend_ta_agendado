package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;
import jakarta.transaction.Transactional;

@Service
public class DeleteUserByUserUseCase {
    private final UserRepository repository;

    public DeleteUserByUserUseCase(UserRepository repository){
        this.repository = repository;
    }

    @Transactional
    public void execute(String userId){

        var user = repository.findById(userId).orElseThrow(()-> new NotFoundException("Usuário não encontrado"));

        repository.deleteById(user.getId());

    }

}
