package com.ensurance.order.entities;

import com.ensurance.order.dto.response.InsuranceHistoryDTO;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class InsurancePolicyLogEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    private InsurancePolicyEntity policy;


    public InsurancePolicyLogEntity() {
    }

    public InsurancePolicyLogEntity(Long id, InsurancePolicyEntity policy) {
        this.id = id;
        this.policy = policy;
    }

    public InsurancePolicyLogEntity(InsurancePolicyEntity policy) {
        this.policy = policy;
    }

    public InsuranceHistoryDTO toDto() {
        return new InsuranceHistoryDTO(this.policy.getStatus(), this.policy.getInsertionDatetime());
    }

    public InsurancePolicyEntity getPolicy() {
        return policy;
    }

    public void setPolicy(InsurancePolicyEntity policy) {
        this.policy = policy;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
