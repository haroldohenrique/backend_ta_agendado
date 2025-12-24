package hhsoftware.com.backend_ta_agendado.domain.entities;

import java.time.LocalDateTime;

import hhsoftware.com.backend_ta_agendado.domain.enums.AgendamentoStatus;
import hhsoftware.com.backend_ta_agendado.domain.exceptions.InvalidOperationException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//entidade de agendamentos

@Entity(name = "Agendamento")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AgendamentoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "CHAR(36)")
    private String id;

    @Column(name = "date_hour", nullable = false)
    private LocalDateTime dateHour;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AgendamentoStatus status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = true)
    private UserEntity userEntity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "company_id", nullable = false)
    private CompanyEntity companyEntity;

    @Column(nullable = true)
    private String motivoBloqueio;
    
    public void changeStatus(AgendamentoStatus newStatus, String callerId, String role) {

        if (this.status == AgendamentoStatus.DONE || this.status == AgendamentoStatus.CANCELED)
            throw new InvalidOperationException("Agendamentos concluídos/cancelados não podem ser alterados.");

        if (role.equals("ROLE_USER"))
            validateUserAction(callerId, newStatus);
        else if (role.equals("ROLE_COMPANY"))
            validateCompanyAction(callerId, newStatus);
        else
            throw new InvalidOperationException("Perfil não autorizado.");

        this.status = newStatus;
    }

    //Regras do usuário final
    private void validateUserAction(String callerId, AgendamentoStatus newStatus) {

        if (!this.userEntity.getId().equals(callerId))
            throw new InvalidOperationException("Usuário só pode alterar seus próprios agendamentos.");

        if (this.status != AgendamentoStatus.PENDING)
            throw new InvalidOperationException("Usuário só pode alterar enquanto estiver PENDING.");

        if (newStatus != AgendamentoStatus.CANCELED)
            throw new InvalidOperationException("Usuário só pode cancelar o agendamento.");
    }

    //Regras da empresa
    private void validateCompanyAction(String callerId, AgendamentoStatus newStatus) {

        if (!this.companyEntity.getId().equals(callerId))
            throw new InvalidOperationException("Empresa não tem acesso a este agendamento.");

        // Não pode concluir algo que nem foi confirmado
        if (this.status == AgendamentoStatus.PENDING && newStatus == AgendamentoStatus.DONE)
            throw new InvalidOperationException("Não é possível finalizar algo pendente sem confirmar.");

        // CONFIRMED → DONE, CANCELED, NO_SHOW
        if (this.status == AgendamentoStatus.CONFIRMED
                && !(newStatus == AgendamentoStatus.DONE ||
                        newStatus == AgendamentoStatus.NO_SHOW ||
                        newStatus == AgendamentoStatus.CANCELED))
            throw new InvalidOperationException("Status inválido para empresa.");

        // PENDING → apenas CONFIRMED ou CANCELED
        if (this.status == AgendamentoStatus.PENDING
                && !(newStatus == AgendamentoStatus.CONFIRMED ||
                        newStatus == AgendamentoStatus.CANCELED))
            throw new InvalidOperationException("Status inválido para empresa.");
    }
}