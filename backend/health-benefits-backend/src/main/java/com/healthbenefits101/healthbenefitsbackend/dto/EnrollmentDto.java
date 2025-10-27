package com.healthbenefits101.healthbenefitsbackend.dto;

import com.healthbenefits101.healthbenefitsbackend.entity.Accumulator;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnrollmentDto {
    private UUID id;
    private UUID memberId;
    private UUID planId;
    private LocalDate coverageStart;
    private LocalDate coverageEnd;
    private Boolean active;
    private List<AccumulatorDto> accumulators;
}
