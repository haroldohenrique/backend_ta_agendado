package hhsoftware.com.backend_ta_agendado.unit.application.usecases;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoCreateDTO;
import hhsoftware.com.backend_ta_agendado.application.dtos.AgendamentoResponseDTO;
import hhsoftware.com.backend_ta_agendado.application.mappers.AgendamentoMapper;
import hhsoftware.com.backend_ta_agendado.application.usecases.CreateAgendamentoByUserUseCase;
import hhsoftware.com.backend_ta_agendado.domain.entities.AgendamentoEntity;
import hhsoftware.com.backend_ta_agendado.domain.entities.CompanyEntity;
import hhsoftware.com.backend_ta_agendado.domain.entities.UserEntity;
import hhsoftware.com.backend_ta_agendado.domain.repositories.AgendamentoRepository;
import hhsoftware.com.backend_ta_agendado.domain.repositories.UserRepository;
import hhsoftware.com.backend_ta_agendado.domain.services.AvailabilityValidationService;

@ExtendWith(MockitoExtension.class)
public class CreateAgendamentoByUserUseCaseTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private AgendamentoRepository agendamentoRepository;

    @Mock
    private AgendamentoMapper agendamentoMapper;

    @Mock
    private AvailabilityValidationService availabilityValidationService;

    @InjectMocks
    private CreateAgendamentoByUserUseCase useCase;

    @Test
    @DisplayName("deve ser possível criar um agendamento por usuário")
    public void deve_ser_possivel_criar_um_agendamento_por_usuario() {
        String userId = "user-123";
        String companyId = "company-123";
        LocalDateTime dateHour = LocalDateTime.of(2026, 1, 10, 14, 0);

        var dto = new AgendamentoCreateDTO();
        dto.setCompanyId(companyId);
        dto.setDateHour(dateHour);

        UserEntity user = mock(UserEntity.class);
        CompanyEntity company = mock(CompanyEntity.class);

        when(company.getId()).thenReturn(companyId);
        when(user.getCompanies()).thenReturn(List.of(company));

        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        doNothing().when(availabilityValidationService).validate(dateHour, companyId);

        AgendamentoEntity entity = mock(AgendamentoEntity.class);
        AgendamentoEntity saved = mock(AgendamentoEntity.class);

        when(agendamentoMapper.toEntity(dto, user, company)).thenReturn(entity);
        when(agendamentoRepository.save(entity)).thenReturn(saved);

        AgendamentoResponseDTO expectedResponse = mock(AgendamentoResponseDTO.class);
        when(agendamentoMapper.toResponse(saved)).thenReturn(expectedResponse);

        AgendamentoResponseDTO result = useCase.execute(dto, userId);

        assertSame(expectedResponse, result);

        verify(userRepository).findById(userId);
        verify(availabilityValidationService).validate(dateHour, companyId);
        verify(agendamentoMapper).toEntity(dto, user, company);
        verify(agendamentoRepository).save(entity);
        verify(agendamentoMapper).toResponse(saved);

        verifyNoMoreInteractions(userRepository, availabilityValidationService, agendamentoMapper,
                agendamentoRepository);
    }

    @Test
    @DisplayName("deve lançar NotFoundException quando usuário não existir")
    void deve_lancar_quando_usuario_nao_existir() {
        String userId = "user-x";

        var dto = new AgendamentoCreateDTO();
        dto.setCompanyId("company-1");
        dto.setDateHour(LocalDateTime.now().plusDays(1));

        when(userRepository.findById(userId)).thenReturn(Optional.empty());

        org.junit.jupiter.api.Assertions.assertThrows(
                hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException.class,
                () -> useCase.execute(dto, userId));

        verify(userRepository).findById(userId);
        verifyNoMoreInteractions(userRepository);
        verifyNoInteractions(agendamentoMapper, availabilityValidationService, agendamentoRepository);
    }

    @Test
    @DisplayName("deve lançar NotFoundException quando usuário não pertence à empresa")
    void deve_lancar_quando_usuario_nao_pertence_a_empresa() {
        String userId = "user-123";
        String companyId = "company-456";

        var dto = new AgendamentoCreateDTO();
        dto.setCompanyId(companyId);
        dto.setDateHour(LocalDateTime.now().plusDays(1));

        UserEntity user = mock(UserEntity.class);

        CompanyEntity otherCompany = mock(CompanyEntity.class);
        when(otherCompany.getId()).thenReturn("other-company");

        when(user.getCompanies()).thenReturn(List.of(otherCompany));
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));

        org.junit.jupiter.api.Assertions.assertThrows(
                hhsoftware.com.backend_ta_agendado.domain.exceptions.NotFoundException.class,
                () -> useCase.execute(dto, userId));

        verify(userRepository).findById(userId);
        verifyNoInteractions(availabilityValidationService, agendamentoMapper, agendamentoRepository);
        verifyNoMoreInteractions(userRepository);
    }

}
