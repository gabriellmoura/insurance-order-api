package com.ensurance.order.repository;

import com.ensurance.order.entities.InsurancePolicyLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InsurancePolicyLogRepository extends JpaRepository<InsurancePolicyLogEntity, Long> {
}
