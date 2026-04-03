package com.ensurance.order.dto.response;

import com.ensurance.order.enums.InsuranceStatusEnum;
import com.ensurance.order.enums.InsuranceTypesEnum;
import com.ensurance.order.enums.SalesChannelEnum;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record InsuranceResponseDTO(
        UUID id,

        UUID productId,

        UUID personId,

        InsuranceStatusEnum status,

        InsuranceTypesEnum ensuranceTypes,

        SalesChannelEnum salesChannel,

        LocalDateTime insertionDatetime,

        List<CoverageResponseDTO> coverages,
        
        List<String> assistances,

        List<InsuranceHistoryDTO> history
) {


}
