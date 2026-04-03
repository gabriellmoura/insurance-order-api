package com.ensurance.order.dto.request;

import com.ensurance.order.entities.CoverageEntity;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record CoverageRequestDTO(
        @NotNull(message = "name must not be null")
        String name,

        @NotNull(message = "amount must not be null")
        BigDecimal amount
) {

    public CoverageEntity toEntity() {
        return new CoverageEntity(this.name, this.amount);
    }
}
