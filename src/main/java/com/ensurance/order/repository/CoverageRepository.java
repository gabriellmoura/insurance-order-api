package com.ensurance.order.repository;

import com.ensurance.order.entities.CoverageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CoverageRepository extends JpaRepository<CoverageEntity, Long> {
}
