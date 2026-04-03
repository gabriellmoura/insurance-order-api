package com.ensurance.order.service;

import com.ensurance.order.clients.fraud.CustomerFraudCheckClient;
import com.ensurance.order.entities.InsurancePolicyEntity;
import com.ensurance.order.entities.InsurancePolicyLogEntity;
import com.ensurance.order.enums.InsuranceStatusEnum;
import com.ensurance.order.repository.InsurancePolicyLogRepository;
import com.ensurance.order.repository.InsurancePolicyRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class FraudAnalysisService {

    private static final Logger log = LoggerFactory.getLogger(FraudAnalysisService.class);

    private final InsurancePolicyRepository insurancePolicyRepository;

    private final InsurancePolicyLogRepository insurancePolicyLogRepository;

    private final CustomerFraudCheckClient client;

    private final RiskEvaluationService riskEvaluationService;

    public FraudAnalysisService(InsurancePolicyRepository insurancePolicyRepository,
                                InsurancePolicyLogRepository insurancePolicyLogRepository,
                                CustomerFraudCheckClient client, RiskEvaluationService riskEvaluationService) {
        this.insurancePolicyRepository = insurancePolicyRepository;
        this.insurancePolicyLogRepository = insurancePolicyLogRepository;
        this.client = client;
        this.riskEvaluationService = riskEvaluationService;
    }

    @Async("FraudAnalysisService.analysis-ThreadExecutor")
    public void analysis(UUID policyId) {
        final var insurancePolicyEntity = insurancePolicyRepository.findById(policyId).get();

        if (!insurancePolicyEntity.getStatus().equals(InsuranceStatusEnum.RECEIVED)) {
            log.info("Policy with ID {} is not in received status then system is ignoring.", policyId);
            return;
        }

        final var fraudResponseEntity = this.client.get(policyId);
        if (fraudResponseEntity.getStatusCode().is2xxSuccessful()) {
            final boolean isApprovedRiskEvaluation = riskEvaluationService.isApproved(insurancePolicyEntity,
                    fraudResponseEntity.getBody().classificationEnum());

            log.info("InsurancePolicyEntity {} — PersonID {} classified as {}", insurancePolicyEntity, insurancePolicyEntity.getPersonId(),
                    fraudResponseEntity.getBody().classificationEnum());

            if (isApprovedRiskEvaluation) {
                insurancePolicyEntity.setStatus(InsuranceStatusEnum.APPROVED);
            } else {
                insurancePolicyEntity.setStatus(InsuranceStatusEnum.REJECTED);
            }
            insurancePolicyRepository.save(insurancePolicyEntity);
            generateLogEvent(insurancePolicyEntity);


            return;
        }
        log.info("InsurancePolicyEntity {} — PersonID {} has an error when requesting Fraud API with status code {}",
                insurancePolicyEntity, insurancePolicyEntity.getPersonId(), fraudResponseEntity.getStatusCode());
        insurancePolicyEntity.setStatus(InsuranceStatusEnum.REJECTED);
        insurancePolicyRepository.save(insurancePolicyEntity);
        generateLogEvent(insurancePolicyEntity);
    }

    private void generateLogEvent(InsurancePolicyEntity insurancePolicyEntity) {
        final var insurancePolicyLogEntity = new InsurancePolicyLogEntity(insurancePolicyEntity);
        insurancePolicyLogRepository.save(insurancePolicyLogEntity);
    }
}
