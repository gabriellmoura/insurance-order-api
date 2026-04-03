package com.ensurance.order.controller;

import com.ensurance.order.dto.response.InsuranceResponseDTO;
import com.ensurance.order.enums.InsuranceStatusEnum;
import com.ensurance.order.enums.InsuranceTypesEnum;
import com.ensurance.order.enums.SalesChannelEnum;
import com.ensurance.order.exceptions.NotFoundException;
import com.ensurance.order.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(InsuranceController.class)
class InsuranceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private InsuranceService service;

    private static final UUID ID = UUID.fromString("00000000-0000-0000-0000-000000000001");
    private static final UUID PRODUCT_ID = UUID.fromString("00000000-0000-0000-0000-000000000002");
    private static final UUID PERSON_ID = UUID.fromString("00000000-0000-0000-0000-000000000003");

    private InsuranceResponseDTO buildResponse() {
        return new InsuranceResponseDTO(ID, PRODUCT_ID, PERSON_ID,
                InsuranceStatusEnum.RECEIVED, InsuranceTypesEnum.LIFE,
                SalesChannelEnum.APP, LocalDateTime.now(), List.of(), List.of("assistance1"), List.of());
    }

    private String validRequestBody() {
        return """
                {
                  "productId": "%s",
                  "personId": "%s",
                  "totalMonthlyPremiumAccount": 100.00,
                  "insuredAmount": 100000.00,
                  "category": "LIFE",
                  "paymentMethod": "CREDIT_CARD",
                  "salesChannel": "APP",
                  "coverages": [{ "name": "coverage", "amount": 50000.00 }],
                  "assistances": ["assistance1"]
                }
                """.formatted(PRODUCT_ID, PERSON_ID);
    }

    @Test
    void create_validRequest_returns200WithBody() throws Exception {
        when(service.create(any(), any())).thenReturn(buildResponse());

        mockMvc.perform(post("/insurance")
                        .header("id", ID.toString())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(validRequestBody()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(ID.toString()))
                .andExpect(jsonPath("$.personId").value(PERSON_ID.toString()));
    }

    @Test
    void create_missingProductId_returns400() throws Exception {
        String body = """
                {
                  "personId": "%s",
                  "totalMonthlyPremiumAccount": 100.00,
                  "insuredAmount": 100000.00,
                  "category": "LIFE",
                  "paymentMethod": "CREDIT_CARD",
                  "salesChannel": "APP",
                  "coverages": [{ "name": "coverage", "amount": 50000.00 }],
                  "assistances": ["assistance1"]
                }
                """.formatted(PERSON_ID);

        mockMvc.perform(post("/insurance")
                        .header("id", ID.toString())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest());
    }

    @Test
    void create_emptyCoverages_returns400() throws Exception {
        String body = """
                {
                  "productId": "%s",
                  "personId": "%s",
                  "totalMonthlyPremiumAccount": 100.00,
                  "insuredAmount": 100000.00,
                  "category": "LIFE",
                  "paymentMethod": "CREDIT_CARD",
                  "salesChannel": "APP",
                  "coverages": [],
                  "assistances": ["assistance1"]
                }
                """.formatted(PRODUCT_ID, PERSON_ID);

        mockMvc.perform(post("/insurance")
                        .header("id", ID.toString())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest());
    }

    @Test
    void create_emptyAssistances_returns400() throws Exception {
        String body = """
                {
                  "productId": "%s",
                  "personId": "%s",
                  "totalMonthlyPremiumAccount": 100.00,
                  "insuredAmount": 100000.00,
                  "category": "LIFE",
                  "paymentMethod": "CREDIT_CARD",
                  "salesChannel": "APP",
                  "coverages": [{ "name": "coverage", "amount": 50000.00 }],
                  "assistances": []
                }
                """.formatted(PRODUCT_ID, PERSON_ID);

        mockMvc.perform(post("/insurance")
                        .header("id", ID.toString())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(body))
                .andExpect(status().isBadRequest());
    }

    @Test
    void findById_whenFound_returns200() throws Exception {
        when(service.findById(ID)).thenReturn(buildResponse());

        mockMvc.perform(get("/insurance/{id}", ID))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(ID.toString()));
    }

    @Test
    void findById_whenNotFound_returns404() throws Exception {
        when(service.findById(ID)).thenThrow(new NotFoundException("not found"));

        mockMvc.perform(get("/insurance/{id}", ID))
                .andExpect(status().isNotFound());
    }
}
