package com.healthbenefits101.healthbenefitsbackend.dto;

import com.healthbenefits101.healthbenefitsbackend.entity.enums.PlanType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanDto {
    UUID id;
    String name;         // e.g., "Gold PPO"
    PlanType type;       // PPO/HMO/...
    String networkName;  // e.g., "Prime"
    Integer planYear;    // e.g., 2025
}
