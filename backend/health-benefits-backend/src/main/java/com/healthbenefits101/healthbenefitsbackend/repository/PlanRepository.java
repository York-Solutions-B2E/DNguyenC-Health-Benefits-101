package com.healthbenefits101.healthbenefitsbackend.repository;

import com.healthbenefits101.healthbenefitsbackend.entity.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface PlanRepository extends JpaRepository<Plan, UUID> {
}
