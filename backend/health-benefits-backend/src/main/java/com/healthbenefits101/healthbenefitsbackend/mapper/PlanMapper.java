package com.healthbenefits101.healthbenefitsbackend.mapper;

import com.healthbenefits101.healthbenefitsbackend.dto.PlanDto;
import com.healthbenefits101.healthbenefitsbackend.entity.Plan;

public class PlanMapper {
    public static PlanDto mapToPlanDto(Plan plan) {
       return new PlanDto(
               plan.getId(),
               plan.getName(),
               plan.getType(),
               plan.getNetworkName(),
               plan.getPlanYear()
       );
    }
    public static Plan mapToPlan(PlanDto planDto) {
        return new Plan(
                planDto.getId(),
                planDto.getName(),
                planDto.getType(),
                planDto.getNetworkName(),
                planDto.getPlanYear()
        );
    }
}
