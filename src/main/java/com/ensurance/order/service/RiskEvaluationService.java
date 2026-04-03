package com.ensurance.order.service;

import com.ensurance.order.entities.InsurancePolicyEntity;
import com.ensurance.order.enums.InsuranceTypesEnum;
import com.ensurance.order.enums.RiskClassificationEnum;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class RiskEvaluationService {

    public boolean isApproved(InsurancePolicyEntity policy, RiskClassificationEnum classification) {
        final var amount = policy.getInsuredAmount();
        final var category = policy.getInsuranceTypes();

        return switch (classification) {
            case REGULAR       -> validateRegular(amount, category);
            case HIGH_RISK     -> validateHighRisk(amount, category);
            case PREFERENTIAL  -> validatePreferential(amount, category);
            case NO_INFORMATION -> validateNoInformation(amount, category);
        };
    }

    private boolean validateRegular(BigDecimal amount, InsuranceTypesEnum category) {
        return switch (category) {
            case LIFE, RESIDENTIAL -> amount.compareTo(new BigDecimal("500000.00")) <= 0;
            case AUTO              -> amount.compareTo(new BigDecimal("350000.00")) <= 0;
            default                -> amount.compareTo(new BigDecimal("255000.00")) <= 0;
        };
    }

    private boolean validateHighRisk(BigDecimal amount, InsuranceTypesEnum category) {
        return switch (category) {
            case AUTO        -> amount.compareTo(new BigDecimal("250000.00")) <= 0;
            case RESIDENTIAL -> amount.compareTo(new BigDecimal("150000.00")) <= 0;
            default          -> amount.compareTo(new BigDecimal("125000.00")) <= 0;
        };
    }

    private boolean validatePreferential(BigDecimal amount, InsuranceTypesEnum category) {
        return switch (category) {
            case LIFE                  -> amount.compareTo(new BigDecimal("800000.00")) < 0;
            case AUTO, RESIDENTIAL     -> amount.compareTo(new BigDecimal("450000.00")) < 0;
            default                    -> amount.compareTo(new BigDecimal("375000.00")) <= 0;
        };
    }

    private boolean validateNoInformation(BigDecimal amount, InsuranceTypesEnum category) {
        return switch (category) {
            case LIFE, RESIDENTIAL -> amount.compareTo(new BigDecimal("200000.00")) <= 0;
            case AUTO              -> amount.compareTo(new BigDecimal("75000.00"))  <= 0;
            default                -> amount.compareTo(new BigDecimal("55000.00"))  <= 0;
        };
    }
}
