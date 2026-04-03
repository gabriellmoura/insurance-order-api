package com.ensurance.order.service;

import com.ensurance.order.dto.request.CoverageRequestDTO;
import com.ensurance.order.dto.request.InsuranceRequestDTO;
import com.ensurance.order.entities.InsurancePolicyEntity;
import com.ensurance.order.enums.InsuranceStatusEnum;
import com.ensurance.order.enums.InsuranceTypesEnum;
import com.ensurance.order.enums.PaymentMethodsEnum;
import com.ensurance.order.enums.SalesChannelEnum;
import com.ensurance.order.exceptions.NotFoundException;
import com.ensurance.order.repository.CoverageRepository;
import com.ensurance.order.repository.InsurancePolicyLogRepository;
import com.ensurance.order.repository.InsurancePolicyRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class InsuranceServiceTest {

    @Mock
    private InsurancePolicyRepository repository;
    @Mock
    private CoverageRepository coverageRepository;
    @Mock
    private InsurancePolicyLogRepository insurancePolicyLogRepository;
    @Mock
    private FraudAnalysisService fraudAnalysisService;

    @InjectMocks
    private InsuranceService service;

    private static final UUID POLICY_ID = UUID.randomUUID();
    private static final UUID PRODUCT_ID = UUID.randomUUID();
    private static final UUID PERSON_ID = UUID.randomUUID();

    private InsurancePolicyEntity buildEntity() {
        var entity = new InsurancePolicyEntity(
                PRODUCT_ID, PERSON_ID,
                new BigDecimal("100.00"), new BigDecimal("100000.00"),
                InsuranceTypesEnum.LIFE, SalesChannelEnum.APP,
                LocalDateTime.now(), new ArrayList<>(), List.of("assistance1"));
        entity.setId(POLICY_ID);
        entity.setStatus(InsuranceStatusEnum.RECEIVED);
        entity.setHistory(List.of());
        return entity;
    }

    private InsuranceRequestDTO buildRequest() {
        return new InsuranceRequestDTO(
                PRODUCT_ID, PERSON_ID,
                new BigDecimal("100.00"), new BigDecimal("100000.00"),
                InsuranceTypesEnum.LIFE, PaymentMethodsEnum.CREDIT_CARD,
                SalesChannelEnum.APP,
                List.of(new CoverageRequestDTO("coverage", new BigDecimal("50000.00"))),
                List.of("assistance1")
        );
    }

    @Test
    void create_whenPolicyAlreadyExists_returnsExistingDTOWithoutSaving() {
        var entity = buildEntity();
        when(repository.findById(POLICY_ID)).thenReturn(Optional.of(entity));

        var result = service.create(buildRequest(), POLICY_ID);

        assertThat(result.id()).isEqualTo(POLICY_ID);
        verify(repository, never()).save(any());
        verifyNoInteractions(fraudAnalysisService);
    }

    @Test
    void create_whenNewPolicy_savesEntityAndCoverages() {
        var entity = buildEntity();
        when(repository.findById(POLICY_ID)).thenReturn(Optional.empty());
        when(repository.save(any())).thenReturn(entity);

        service.create(buildRequest(), POLICY_ID);

        verify(repository).save(any());
        verify(coverageRepository).saveAll(any());
    }

    @Test
    void create_whenNewPolicy_savesLogEntry() {
        var entity = buildEntity();
        when(repository.findById(POLICY_ID)).thenReturn(Optional.empty());
        when(repository.save(any())).thenReturn(entity);

        service.create(buildRequest(), POLICY_ID);

        verify(insurancePolicyLogRepository).save(any());
    }

    @Test
    void create_whenNewPolicy_callsFraudAnalysis() {
        var entity = buildEntity();
        when(repository.findById(POLICY_ID)).thenReturn(Optional.empty());
        when(repository.save(any())).thenReturn(entity);

        service.create(buildRequest(), POLICY_ID);

        verify(fraudAnalysisService).analysis(entity.getId());
    }

    @Test
    void create_whenNewPolicy_setsStatusToReceived() {
        var entity = buildEntity();
        when(repository.findById(POLICY_ID)).thenReturn(Optional.empty());
        when(repository.save(any())).thenReturn(entity);

        service.create(buildRequest(), POLICY_ID);

        var captor = ArgumentCaptor.forClass(InsurancePolicyEntity.class);
        verify(repository).save(captor.capture());
        assertThat(captor.getValue().getStatus()).isEqualTo(InsuranceStatusEnum.RECEIVED);
    }

    @Test
    void findById_whenExists_returnsDTO() {
        var entity = buildEntity();
        when(repository.findById(POLICY_ID)).thenReturn(Optional.of(entity));

        var result = service.findById(POLICY_ID);

        assertThat(result.id()).isEqualTo(POLICY_ID);
        assertThat(result.personId()).isEqualTo(PERSON_ID);
    }

    @Test
    void findById_whenNotFound_throwsNotFoundExceptionWithId() {
        when(repository.findById(POLICY_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(POLICY_ID))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining(POLICY_ID.toString());
    }

    @Test
    void findByPersonId_whenExists_returnsDTO() {
        var entity = buildEntity();
        when(repository.findByPersonId(PERSON_ID)).thenReturn(Optional.of(entity));

        var result = service.findByPersonId(PERSON_ID);

        assertThat(result.personId()).isEqualTo(PERSON_ID);
    }

    @Test
    void findByPersonId_whenNotFound_throwsNotFoundExceptionWithPersonId() {
        when(repository.findByPersonId(PERSON_ID)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> service.findByPersonId(PERSON_ID))
                .isInstanceOf(NotFoundException.class)
                .hasMessageContaining(PERSON_ID.toString());
    }
}
