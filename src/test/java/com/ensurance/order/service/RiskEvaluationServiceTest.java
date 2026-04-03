package com.ensurance.order.service;

import com.ensurance.order.entities.InsurancePolicyEntity;
import com.ensurance.order.enums.InsuranceTypesEnum;
import com.ensurance.order.enums.RiskClassificationEnum;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RiskEvaluationServiceTest {

    private RiskEvaluationService service;

    @BeforeEach
    void setUp() {
        service = new RiskEvaluationService();
    }

    private InsurancePolicyEntity policyWith(BigDecimal amount, InsuranceTypesEnum type) {
        var policy = new InsurancePolicyEntity();
        policy.setInsuredAmount(amount);
        policy.setInsuranceTypes(type);
        return policy;
    }

    // ─── REGULAR ────────────────────────────────────────────────────────────────

    @Test
    void isApproved_regular_life_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("500000.00"), InsuranceTypesEnum.LIFE), RiskClassificationEnum.REGULAR));
    }

    @Test
    void isApproved_regular_life_overLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("500000.01"), InsuranceTypesEnum.LIFE), RiskClassificationEnum.REGULAR));
    }

    @Test
    void isApproved_regular_residential_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("500000.00"), InsuranceTypesEnum.RESIDENTIAL), RiskClassificationEnum.REGULAR));
    }

    @Test
    void isApproved_regular_residential_overLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("500000.01"), InsuranceTypesEnum.RESIDENTIAL), RiskClassificationEnum.REGULAR));
    }

    @Test
    void isApproved_regular_auto_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("350000.00"), InsuranceTypesEnum.AUTO), RiskClassificationEnum.REGULAR));
    }

    @Test
    void isApproved_regular_auto_overLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("350000.01"), InsuranceTypesEnum.AUTO), RiskClassificationEnum.REGULAR));
    }

    @Test
    void isApproved_regular_business_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("255000.00"), InsuranceTypesEnum.BUSINESS), RiskClassificationEnum.REGULAR));
    }

    @Test
    void isApproved_regular_business_overLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("255000.01"), InsuranceTypesEnum.BUSINESS), RiskClassificationEnum.REGULAR));
    }

    @Test
    void isApproved_regular_other_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("255000.00"), InsuranceTypesEnum.OTHER), RiskClassificationEnum.REGULAR));
    }

    // ─── HIGH_RISK ───────────────────────────────────────────────────────────────

    @Test
    void isApproved_highRisk_auto_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("250000.00"), InsuranceTypesEnum.AUTO), RiskClassificationEnum.HIGH_RISK));
    }

    @Test
    void isApproved_highRisk_auto_overLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("250000.01"), InsuranceTypesEnum.AUTO), RiskClassificationEnum.HIGH_RISK));
    }

    @Test
    void isApproved_highRisk_residential_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("150000.00"), InsuranceTypesEnum.RESIDENTIAL), RiskClassificationEnum.HIGH_RISK));
    }

    @Test
    void isApproved_highRisk_residential_overLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("150000.01"), InsuranceTypesEnum.RESIDENTIAL), RiskClassificationEnum.HIGH_RISK));
    }

    @Test
    void isApproved_highRisk_life_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("125000.00"), InsuranceTypesEnum.LIFE), RiskClassificationEnum.HIGH_RISK));
    }

    @Test
    void isApproved_highRisk_life_overLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("125000.01"), InsuranceTypesEnum.LIFE), RiskClassificationEnum.HIGH_RISK));
    }

    @Test
    void isApproved_highRisk_business_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("125000.00"), InsuranceTypesEnum.BUSINESS), RiskClassificationEnum.HIGH_RISK));
    }

    @Test
    void isApproved_highRisk_business_overLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("125000.01"), InsuranceTypesEnum.BUSINESS), RiskClassificationEnum.HIGH_RISK));
    }

    // ─── PREFERENTIAL ────────────────────────────────────────────────────────────

    @Test
    void isApproved_preferential_life_belowLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("799999.99"), InsuranceTypesEnum.LIFE), RiskClassificationEnum.PREFERENTIAL));
    }

    @Test
    void isApproved_preferential_life_atLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("800000.00"), InsuranceTypesEnum.LIFE), RiskClassificationEnum.PREFERENTIAL));
    }

    @Test
    void isApproved_preferential_auto_belowLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("449999.99"), InsuranceTypesEnum.AUTO), RiskClassificationEnum.PREFERENTIAL));
    }

    @Test
    void isApproved_preferential_auto_atLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("450000.00"), InsuranceTypesEnum.AUTO), RiskClassificationEnum.PREFERENTIAL));
    }

    @Test
    void isApproved_preferential_residential_belowLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("449999.99"), InsuranceTypesEnum.RESIDENTIAL), RiskClassificationEnum.PREFERENTIAL));
    }

    @Test
    void isApproved_preferential_residential_atLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("450000.00"), InsuranceTypesEnum.RESIDENTIAL), RiskClassificationEnum.PREFERENTIAL));
    }

    @Test
    void isApproved_preferential_business_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("375000.00"), InsuranceTypesEnum.BUSINESS), RiskClassificationEnum.PREFERENTIAL));
    }

    @Test
    void isApproved_preferential_business_overLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("375000.01"), InsuranceTypesEnum.BUSINESS), RiskClassificationEnum.PREFERENTIAL));
    }

    // ─── NO_INFORMATION ──────────────────────────────────────────────────────────

    @Test
    void isApproved_noInformation_life_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("200000.00"), InsuranceTypesEnum.LIFE), RiskClassificationEnum.NO_INFORMATION));
    }

    @Test
    void isApproved_noInformation_life_overLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("200000.01"), InsuranceTypesEnum.LIFE), RiskClassificationEnum.NO_INFORMATION));
    }

    @Test
    void isApproved_noInformation_residential_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("200000.00"), InsuranceTypesEnum.RESIDENTIAL), RiskClassificationEnum.NO_INFORMATION));
    }

    @Test
    void isApproved_noInformation_residential_overLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("200000.01"), InsuranceTypesEnum.RESIDENTIAL), RiskClassificationEnum.NO_INFORMATION));
    }

    @Test
    void isApproved_noInformation_auto_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("75000.00"), InsuranceTypesEnum.AUTO), RiskClassificationEnum.NO_INFORMATION));
    }

    @Test
    void isApproved_noInformation_auto_overLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("75000.01"), InsuranceTypesEnum.AUTO), RiskClassificationEnum.NO_INFORMATION));
    }

    @Test
    void isApproved_noInformation_business_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("55000.00"), InsuranceTypesEnum.BUSINESS), RiskClassificationEnum.NO_INFORMATION));
    }

    @Test
    void isApproved_noInformation_business_overLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("55000.01"), InsuranceTypesEnum.BUSINESS), RiskClassificationEnum.NO_INFORMATION));
    }

    @Test
    void isApproved_noInformation_other_atLimit_returnsTrue() {
        assertTrue(service.isApproved(policyWith(new BigDecimal("55000.00"), InsuranceTypesEnum.OTHER), RiskClassificationEnum.NO_INFORMATION));
    }

    @Test
    void isApproved_noInformation_other_overLimit_returnsFalse() {
        assertFalse(service.isApproved(policyWith(new BigDecimal("55000.01"), InsuranceTypesEnum.OTHER), RiskClassificationEnum.NO_INFORMATION));
    }
}
