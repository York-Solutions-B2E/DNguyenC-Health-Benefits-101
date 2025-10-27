package com.healthbenefits101.healthbenefitsbackend.service.impl;

import com.healthbenefits101.healthbenefitsbackend.dto.PlanDto;
import com.healthbenefits101.healthbenefitsbackend.entity.Plan;
import com.healthbenefits101.healthbenefitsbackend.exception.ResourceNotFoundException;
import com.healthbenefits101.healthbenefitsbackend.mapper.PlanMapper;
import com.healthbenefits101.healthbenefitsbackend.repository.PlanRepository;
import com.healthbenefits101.healthbenefitsbackend.service.PlanService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class PlanServiceImpl implements PlanService {

    private PlanRepository planRepository;
    @Override
    public PlanDto createPlan(PlanDto planDto) {
        Plan plan = PlanMapper.mapToPlan(planDto);
        Plan savedPlan = planRepository.save(plan);
        return PlanMapper.mapToPlanDto(savedPlan);
    }

    @Override
    public PlanDto getPlanById(UUID planId) {
        Plan plan = planRepository.findById(planId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Plan not found with id: " + planId));
                return PlanMapper.mapToPlanDto(plan);
    }

    @Override
    public List<PlanDto> getAllPlans() {
        List<Plan> plans = planRepository.findAll();
        return plans.stream()
                .map(PlanMapper::mapToPlanDto)
                .collect(Collectors.toList());
    }

    @Override
    public PlanDto updatePlan(UUID planId, PlanDto updatedPlan) {
       Plan plan = planRepository.findById(planId)
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found with id: " + planId));

       plan.setId(updatedPlan.getId());
       plan.setName(updatedPlan.getName());
       plan.setType(updatedPlan.getType());
       plan.setNetworkName(updatedPlan.getNetworkName());
       plan.setPlanYear(updatedPlan.getPlanYear());

       Plan updatedPlanObj = planRepository.save(plan);
       return PlanMapper.mapToPlanDto(updatedPlanObj);
    }




    @Override
    public void deletePlan(UUID planId) {
        Plan plan = planRepository.findById(planId)
                .orElseThrow(() -> new ResourceNotFoundException("Plan not found with id: " + planId));
        planRepository.delete(plan);

    }
}
