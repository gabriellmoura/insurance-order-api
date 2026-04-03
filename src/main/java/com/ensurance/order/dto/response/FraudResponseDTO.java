package com.ensurance.order.dto.response;

import com.ensurance.order.enums.RiskClassificationEnum;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record FraudResponseDTO(
        UUID orderId,

        UUID customerId,

        LocalDateTime analyzeAt,

        RiskClassificationEnum classificationEnum,

        List<OccurrenceResponseDTO> ocurrences
) {

}
