package com.ensurance.order.controller;

import com.ensurance.order.dto.request.InsuranceRequestDTO;
import com.ensurance.order.dto.response.InsuranceResponseDTO;
import com.ensurance.order.service.InsuranceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/insurance")
@Validated
public class InsuranceController {

    private final InsuranceService service;

    public InsuranceController(InsuranceService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<InsuranceResponseDTO> create(@Valid @RequestBody InsuranceRequestDTO requestDTO,
                                                       @RequestHeader(value = "id", required = true) UUID id) {
        return ResponseEntity.ok(service.create(requestDTO, id));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InsuranceResponseDTO> findById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping("/customer/{id}")
    public ResponseEntity<InsuranceResponseDTO> findByPersonId(@PathVariable(name = "id") UUID personId) {
        return ResponseEntity.ok(service.findByPersonId(personId));
    }
}
