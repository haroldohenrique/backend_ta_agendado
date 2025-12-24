package hhsoftware.com.backend_ta_agendado.application.usecases;

import org.springframework.stereotype.Service;

import hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException;
import hhsoftware.com.backend_ta_agendado.domain.repositories.CompanyRepository;
import jakarta.transaction.Transactional;

@Service
public class DeleteCompanyUseCase {

    private final CompanyRepository repository;
    
    public DeleteCompanyUseCase(CompanyRepository repository){
        this.repository = repository;
    }

    @Transactional
    public void execute(String id){
        var companyFinded = repository.findById(id)
        .orElseThrow(()-> new NotFoundException("Company não encontrada."));
        repository.deleteById(companyFinded.getId());
    }
}
