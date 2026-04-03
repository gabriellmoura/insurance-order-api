package com.ensurance.order.clients.fraud;


import com.ensurance.order.dto.response.FraudResponseDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.UUID;

@Service
public class CustomerFraudCheckClient {

    private final RestClient client;

    private final String endpoint;

    public CustomerFraudCheckClient(RestClient client, @Value("${api.endpoints.fraud}") String endpoint) {
        this.client = client;
        this.endpoint = endpoint;
    }

    public ResponseEntity<FraudResponseDTO> get(UUID policyId) {
        return client.get()
                .uri(endpoint, policyId)
                .retrieve()
                .toEntity(FraudResponseDTO.class);
    }

}
