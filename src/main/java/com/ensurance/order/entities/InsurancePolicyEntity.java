package com.ensurance.order.entities;

import com.ensurance.order.dto.response.InsuranceResponseDTO;
import com.ensurance.order.enums.InsuranceStatusEnum;
import com.ensurance.order.enums.InsuranceTypesEnum;
import com.ensurance.order.enums.SalesChannelEnum;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

@Entity
public class InsurancePolicyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false, columnDefinition = "UUID")
    private UUID productId;

    private UUID personId;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal totalMonthlyPremiumAccount;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal insuredAmount;

    @Enumerated(EnumType.STRING)
    private InsuranceStatusEnum status;

    @Enumerated(EnumType.STRING)
    private InsuranceTypesEnum insuranceTypes;

    @Enumerated(EnumType.STRING)
    private SalesChannelEnum salesChannel;

    private LocalDateTime insertionDatetime;

    @Column(nullable = true)
    private LocalDateTime finishDatetime;

    @OneToMany(mappedBy = "policy", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CoverageEntity> coverages;

    @NotNull
    private List<String> assistances;


    @OneToMany(mappedBy = "policy", cascade = CascadeType.ALL)
    private List<InsurancePolicyLogEntity> history;

    public InsurancePolicyEntity() {
    }

    public InsurancePolicyEntity(UUID productId, LocalDateTime insertionDatetime, InsuranceStatusEnum status) {
        this.productId = productId;
        this.insertionDatetime = insertionDatetime;
        this.status = status;
    }

    public InsurancePolicyEntity(UUID productId, UUID personId,
                                 BigDecimal totalMonthlyPremiumAccount, BigDecimal insuredAmount,
                                 InsuranceTypesEnum insuranceTypes, SalesChannelEnum salesChannel, LocalDateTime insertionDatetime,
                                 List<CoverageEntity> coverages, List<String> assistances) {
        this.productId = productId;
        this.personId = personId;
        this.insuranceTypes = insuranceTypes;
        this.salesChannel = salesChannel;
        this.insertionDatetime = insertionDatetime;
        this.coverages = coverages;
        this.assistances = assistances;
        this.totalMonthlyPremiumAccount = totalMonthlyPremiumAccount;
        this.insuredAmount = insuredAmount;
    }

    public InsuranceResponseDTO toDTO() {
        final var histories = this.history
                .stream()
                .map(InsurancePolicyLogEntity::toDto)
                .toList();
        final var coveragesResponseDTO = coverages.stream()
                .map(CoverageEntity::toDTO)
                .toList();

        return new InsuranceResponseDTO(id, productId, personId, status, insuranceTypes, salesChannel,
                insertionDatetime, coveragesResponseDTO, assistances, histories);
    }

    public InsuranceResponseDTO toDTOWithHistoryAndCoverage() {
        return new InsuranceResponseDTO(id, productId, personId, status, insuranceTypes, salesChannel,
                insertionDatetime, Collections.emptyList(), assistances, Collections.emptyList());
    }


    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getProductId() {
        return productId;
    }

    public void setProductId(UUID productId) {
        this.productId = productId;
    }

    public UUID getPersonId() {
        return personId;
    }

    public void setPersonId(UUID personId) {
        this.personId = personId;
    }

    public BigDecimal getTotalMonthlyPremiumAccount() {
        return totalMonthlyPremiumAccount;
    }

    public void setTotalMonthlyPremiumAccount(BigDecimal totalMonthlyPremiumAccount) {
        this.totalMonthlyPremiumAccount = totalMonthlyPremiumAccount;
    }

    public BigDecimal getInsuredAmount() {
        return insuredAmount;
    }

    public void setInsuredAmount(BigDecimal insuredAmount) {
        this.insuredAmount = insuredAmount;
    }

    public InsuranceTypesEnum getInsuranceTypes() {
        return insuranceTypes;
    }

    public void setInsuranceTypes(InsuranceTypesEnum insuranceTypes) {
        this.insuranceTypes = insuranceTypes;
    }

    public InsuranceStatusEnum getStatus() {
        return status;
    }

    public void setStatus(InsuranceStatusEnum status) {
        this.status = status;
    }

    public InsuranceTypesEnum getEnsuranceTypes() {
        return insuranceTypes;
    }

    public void setEnsuranceTypes(InsuranceTypesEnum ensuranceTypes) {
        this.insuranceTypes = ensuranceTypes;
    }

    public SalesChannelEnum getSalesChannel() {
        return salesChannel;
    }

    public void setSalesChannel(SalesChannelEnum salesChannel) {
        this.salesChannel = salesChannel;
    }

    public LocalDateTime getInsertionDatetime() {
        return insertionDatetime;
    }

    public void setInsertionDatetime(LocalDateTime insertionDatetime) {
        this.insertionDatetime = insertionDatetime;
    }

    public LocalDateTime getFinishDatetime() {
        return finishDatetime;
    }

    public void setFinishDatetime(LocalDateTime finishDatetime) {
        this.finishDatetime = finishDatetime;
    }

    public List<CoverageEntity> getCoverages() {
        return coverages;
    }

    public void setCoverages(List<CoverageEntity> coverages) {
        this.coverages = coverages;
    }

    public List<String> getAssistances() {
        return assistances;
    }

    public void setAssistances(List<String> assistances) {
        this.assistances = assistances;
    }

    public List<InsurancePolicyLogEntity> getHistory() {
        return history;
    }

    public void setHistory(List<InsurancePolicyLogEntity> history) {
        this.history = history;
    }

    @Override
    public String toString() {
        return "InsurancePolicyEntity{" +
                "id=" + id +
                ", productId=" + productId +
                ", personId=" + personId +
                ", totalMonthlyPremiumAccount=" + totalMonthlyPremiumAccount +
                ", insuredAmount=" + insuredAmount +
                ", status=" + status +
                ", insuranceTypes=" + insuranceTypes +
                ", salesChannel=" + salesChannel +
                ", insertionDatetime=" + insertionDatetime +
                ", finishDatetime=" + finishDatetime +
                ", coverages=" + coverages +
                ", assistances=" + assistances +
                ", history=" + history +
                '}';
    }
}
