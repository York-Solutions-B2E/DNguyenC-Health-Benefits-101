package com.healthbenefits101.healthbenefitsbackend.dto;

import com.healthbenefits101.healthbenefitsbackend.entity.enums.AccumulatorType;
import com.healthbenefits101.healthbenefitsbackend.entity.enums.NetworkTier;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccumulatorDto {
    private UUID id;
    private UUID enrollmentId;
    private AccumulatorType type;       // DEDUCTIBLE or OOP_MAX
    private NetworkTier tier;           // IN_NETWORK/OUT_OF_NETWORK
    private BigDecimal limitAmount;     // e.g., 1500.00
    private BigDecimal usedAmount;      // e.g., 300.00
}
