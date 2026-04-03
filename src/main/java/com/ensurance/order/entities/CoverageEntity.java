package com.ensurance.order.entities;

import com.ensurance.order.dto.response.CoverageResponseDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.math.BigDecimal;

@Entity
public class CoverageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "policy_id")
    private InsurancePolicyEntity policy;

    public CoverageEntity() {
    }

    public CoverageEntity(String name, BigDecimal amount) {
        this.name = name;
        this.amount = amount;
    }

    public CoverageEntity(String name, BigDecimal amount, InsurancePolicyEntity policy) {
        this.name = name;
        this.amount = amount;
        this.policy = policy;
    }

    public CoverageEntity(Long id, String name, BigDecimal amount, InsurancePolicyEntity policy) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.policy = policy;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public InsurancePolicyEntity getPolicy() {
        return policy;
    }

    public void setPolicy(InsurancePolicyEntity policy) {
        this.policy = policy;
    }

    public CoverageResponseDTO toDTO() {
        return new CoverageResponseDTO(this.name, this.amount);
    }

}
