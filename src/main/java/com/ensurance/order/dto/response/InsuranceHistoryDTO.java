package com.ensurance.order.dto.response;

import com.ensurance.order.enums.InsuranceStatusEnum;

import java.time.LocalDateTime;

public record InsuranceHistoryDTO(
        InsuranceStatusEnum status,

        LocalDateTime timestamp
) {
}
