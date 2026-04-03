package com.ensurance.order.dto.request;

import com.ensurance.order.entities.InsurancePolicyEntity;
import com.ensurance.order.enums.InsuranceTypesEnum;
import com.ensurance.order.enums.PaymentMethodsEnum;
import com.ensurance.order.enums.SalesChannelEnum;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record InsuranceRequestDTO(
        @NotNull(message = "productId must not be null")
        UUID productId,

        @NotNull(message = "personId must not be null")
        UUID personId,


        @NotNull(message = "totalMonthlyPremiumAccount must not be null")
        BigDecimal totalMonthlyPremiumAccount,

        @NotNull(message = "insuredAmount must not be null")
        BigDecimal insuredAmount,

        @NotNull(message = "category must not be null")
        InsuranceTypesEnum category,

        @NotNull(message = "paymentMethod must not be null")
        PaymentMethodsEnum paymentMethod,

        @NotNull(message = "paymentMethod must not be null")
        SalesChannelEnum salesChannel,


        @NotNull(message = "coverages must not be null")
        @Size(min = 1, message = "coverages must contain at least one item")
        List<CoverageRequestDTO> coverages,

        @NotNull(message = "assistances must not be null")
        @Size(min = 1, message = "assistances must contain at least one item")
        List<String> assistances

) {
    public InsurancePolicyEntity toEntity() {
        final var coveragesEntity = coverages.stream().map(CoverageRequestDTO::toEntity).toList();
        var entity = new InsurancePolicyEntity(productId, personId, totalMonthlyPremiumAccount, insuredAmount,
                category, salesChannel, LocalDateTime.now(), coveragesEntity, assistances);
        return entity;
    }
}
