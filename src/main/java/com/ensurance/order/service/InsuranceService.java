package com.ensurance.order.service;

import com.ensurance.order.dto.request.InsuranceRequestDTO;
import com.ensurance.order.dto.response.InsuranceResponseDTO;
import com.ensurance.order.entities.InsurancePolicyEntity;
import com.ensurance.order.entities.InsurancePolicyLogEntity;
import com.ensurance.order.exceptions.NotFoundException;
import com.ensurance.order.repository.CoverageRepository;
import com.ensurance.order.repository.InsurancePolicyLogRepository;
import com.ensurance.order.repository.InsurancePolicyRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

import static com.ensurance.order.enums.InsuranceStatusEnum.RECEIVED;

@Service
public class InsuranceService {

    private final InsurancePolicyRepository repository;

    private final CoverageRepository coverageRepository;

    private final InsurancePolicyLogRepository insurancePolicyLogRepository;

    private final FraudAnalysisService fraudAnalysisService;

    public InsuranceService(InsurancePolicyRepository repository, CoverageRepository coverageRepository,
                            InsurancePolicyLogRepository insurancePolicyLogRepository,
                            FraudAnalysisService fraudAnalysisService) {
        this.repository = repository;
        this.coverageRepository = coverageRepository;
        this.insurancePolicyLogRepository = insurancePolicyLogRepository;
        this.fraudAnalysisService = fraudAnalysisService;
    }

    public InsuranceResponseDTO create(InsuranceRequestDTO requestDTO, UUID id) {
        final var existancePolicyOptional = repository.findById(id);
        if (existancePolicyOptional.isPresent()) {
            return existancePolicyOptional.get().toDTO();
        }
        final var entity = requestDTO.toEntity();
        entity.setStatus(RECEIVED);

        final var responseEntity = repository.save(entity);

        //TODO chamar o repositoy do coverage
        var coverages = entity.getCoverages();
        coverages.stream()
                .forEach(coverageEntity -> coverageEntity.setPolicy(entity));
        coverageRepository.saveAll(coverages);
        entity.setCoverages(coverages);

        //TODO chamar a classe de log da seguro
        final var insuranceLogEntity = new InsurancePolicyLogEntity(entity);
        insurancePolicyLogRepository.save(insuranceLogEntity);

        //TODO chamar a API de fraude async
        fraudAnalysisService.analysis(responseEntity.getId());
        return responseEntity.toDTO();
    }

    public InsuranceResponseDTO findById(UUID id) {
        return repository.findById(id).stream()
                .findFirst()
                .map(InsurancePolicyEntity::toDTO)
                .orElseThrow(() -> new NotFoundException("Ensurance not found by id " + id));
    }

    public InsuranceResponseDTO findByPersonId(UUID personId) {
        return repository.findByPersonId(personId).stream()
                .findFirst()
                .map(InsurancePolicyEntity::toDTO)
                .orElseThrow(() -> new NotFoundException("Ensurance not found by customerId " + personId));
    }


}
