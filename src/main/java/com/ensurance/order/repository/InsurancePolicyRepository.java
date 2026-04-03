package com.ensurance.order.repository;

import com.ensurance.order.entities.InsurancePolicyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface InsurancePolicyRepository extends JpaRepository<InsurancePolicyEntity, UUID> {

    Optional<InsurancePolicyEntity> findByPersonId(UUID personId);

}
