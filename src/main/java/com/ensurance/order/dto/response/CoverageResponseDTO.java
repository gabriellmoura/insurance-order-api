package com.ensurance.order.dto.response;

import java.math.BigDecimal;

public record CoverageResponseDTO(
        String name,

        BigDecimal amount
) {
}
