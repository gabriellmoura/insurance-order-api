package com.ensurance.order.service;

import com.ensurance.order.clients.fraud.CustomerFraudCheckClient;
import com.ensurance.order.dto.response.FraudResponseDTO;
import com.ensurance.order.entities.InsurancePolicyEntity;
import com.ensurance.order.enums.InsuranceStatusEnum;
import com.ensurance.order.enums.InsuranceTypesEnum;
import com.ensurance.order.enums.RiskClassificationEnum;
import com.ensurance.order.enums.SalesChannelEnum;
import com.ensurance.order.repository.InsurancePolicyLogRepository;
import com.ensurance.order.repository.InsurancePolicyRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FraudAnalysisServiceTest {

    @Mock
    private InsurancePolicyRepository insurancePolicyRepository;
    @Mock
    private InsurancePolicyLogRepository insurancePolicyLogRepository;
    @Mock
    private CustomerFraudCheckClient client;
    @Mock
    private RiskEvaluationService riskEvaluationService;

    @InjectMocks
    private FraudAnalysisService service;

    private static final UUID POLICY_ID = UUID.randomUUID();
    private static final UUID PERSON_ID = UUID.randomUUID();

    private InsurancePolicyEntity buildEntity(InsuranceStatusEnum status) {
        var entity = new InsurancePolicyEntity(
                UUID.randomUUID(), PERSON_ID,
                new BigDecimal("100.00"), new BigDecimal("100000.00"),
                InsuranceTypesEnum.LIFE, SalesChannelEnum.APP,
                LocalDateTime.now(), new ArrayList<>(), List.of("assistance"));
        entity.setId(POLICY_ID);
        entity.setStatus(status);
        entity.setHistory(List.of());
        return entity;
    }

    private FraudResponseDTO buildFraudResponse(RiskClassificationEnum classification) {
        return new FraudResponseDTO(POLICY_ID, PERSON_ID, LocalDateTime.now(), classification, List.of());
    }

    @Test
    void analysis_whenPolicyNotInReceivedStatus_skipsProcessing() {
        var entity = buildEntity(InsuranceStatusEnum.APPROVED);
        when(insurancePolicyRepository.findById(POLICY_ID)).thenReturn(Optional.of(entity));

        service.analysis(POLICY_ID);

        verifyNoInteractions(client);
        verify(insurancePolicyRepository, never()).save(any());
        verifyNoInteractions(insurancePolicyLogRepository);
    }

    @Test
    void analysis_whenFraudResponseOkAndRiskApproved_setsApprovedStatus() {
        var entity = buildEntity(InsuranceStatusEnum.RECEIVED);
        when(insurancePolicyRepository.findById(POLICY_ID)).thenReturn(Optional.of(entity));
        when(client.get(POLICY_ID)).thenReturn(ResponseEntity.ok(buildFraudResponse(RiskClassificationEnum.REGULAR)));
        when(riskEvaluationService.isApproved(entity, RiskClassificationEnum.REGULAR)).thenReturn(true);

        service.analysis(POLICY_ID);

        assertThat(entity.getStatus()).isEqualTo(InsuranceStatusEnum.APPROVED);
        verify(insurancePolicyRepository).save(entity);
        verify(insurancePolicyLogRepository).save(any());
    }

    @Test
    void analysis_whenFraudResponseOkAndRiskRejected_setsRejectedStatus() {
        var entity = buildEntity(InsuranceStatusEnum.RECEIVED);
        when(insurancePolicyRepository.findById(POLICY_ID)).thenReturn(Optional.of(entity));
        when(client.get(POLICY_ID)).thenReturn(ResponseEntity.ok(buildFraudResponse(RiskClassificationEnum.HIGH_RISK)));
        when(riskEvaluationService.isApproved(entity, RiskClassificationEnum.HIGH_RISK)).thenReturn(false);

        service.analysis(POLICY_ID);

        assertThat(entity.getStatus()).isEqualTo(InsuranceStatusEnum.REJECTED);
        verify(insurancePolicyRepository).save(entity);
        verify(insurancePolicyLogRepository).save(any());
    }

    @Test
    void analysis_whenFraudResponseIsError_setsRejectedStatusWithoutCallingRisk() {
        var entity = buildEntity(InsuranceStatusEnum.RECEIVED);
        when(insurancePolicyRepository.findById(POLICY_ID)).thenReturn(Optional.of(entity));
        when(client.get(POLICY_ID)).thenReturn(ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(null));

        service.analysis(POLICY_ID);

        assertThat(entity.getStatus()).isEqualTo(InsuranceStatusEnum.REJECTED);
        verify(insurancePolicyRepository).save(entity);
        verify(insurancePolicyLogRepository).save(any());
        verifyNoInteractions(riskEvaluationService);
    }

    @Test
    void analysis_whenApproved_logsEventOnce() {
        var entity = buildEntity(InsuranceStatusEnum.RECEIVED);
        when(insurancePolicyRepository.findById(POLICY_ID)).thenReturn(Optional.of(entity));
        when(client.get(POLICY_ID)).thenReturn(ResponseEntity.ok(buildFraudResponse(RiskClassificationEnum.PREFERENTIAL)));
        when(riskEvaluationService.isApproved(any(), any())).thenReturn(true);

        service.analysis(POLICY_ID);

        verify(insurancePolicyLogRepository).save(any());
    }
}
