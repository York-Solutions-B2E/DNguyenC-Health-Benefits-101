package com.healthbenefits101.healthbenefitsbackend.service;

import com.healthbenefits101.healthbenefitsbackend.dto.PlanDto;

import java.util.List;
import java.util.UUID;

public interface PlanService {
    PlanDto createPlan(PlanDto planDto);

    PlanDto getPlanById(UUID planId);

    List<PlanDto> getAllPlans();

    PlanDto updatePlan(UUID planId, PlanDto updatedPlan);

    void deletePlan(UUID planId);
}
