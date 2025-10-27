package com.healthbenefits101.healthbenefitsbackend.dto;

import com.healthbenefits101.healthbenefitsbackend.entity.ClaimLine;
import com.healthbenefits101.healthbenefitsbackend.entity.ClaimStatusEvent;
import com.healthbenefits101.healthbenefitsbackend.entity.enums.ClaimStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClaimDto {
    private UUID id;
    private String claimNumber;         // human-friendly key for UI
    private UUID memberId;
    private UUID providerId;
    private LocalDate serviceStartDate;
    private LocalDate serviceEndDate;
    private LocalDate receivedDate;
    private ClaimStatus status;
    private BigDecimal totalBilled;
    private BigDecimal totalAllowed;
    private BigDecimal totalPlanPaid;
    private BigDecimal totalMemberResponsibility;
    private List<ClaimLineDto> lines;
    private List<ClaimStatusEventDto> statusHistory;
    private OffsetDateTime updatedAt;
}
