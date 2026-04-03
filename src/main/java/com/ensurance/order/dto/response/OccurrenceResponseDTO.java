package com.ensurance.order.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record OccurrenceResponseDTO(
        UUID id,

        UUID productId,

        String type,

        String description,

        LocalDateTime createdAt,

        LocalDateTime updatedAt
) {


    
}
