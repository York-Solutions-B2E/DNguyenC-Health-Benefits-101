package com.healthbenefits101.healthbenefitsbackend.entity;

import com.healthbenefits101.healthbenefitsbackend.entity.enums.PlanType;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="plans")
public class Plan {
    UUID id;
    String name;         // e.g., "Gold PPO"
    PlanType type;       // PPO/HMO/...
    String networkName;  // e.g., "Prime"
    Integer planYear;    // e.g., 2025
}
