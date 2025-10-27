package com.healthbenefits101.healthbenefitsbackend.dto;

import com.healthbenefits101.healthbenefitsbackend.entity.enums.ClaimStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClaimStatusEventDto {
    private UUID id;
    private UUID claimId;
    private ClaimStatus status;
    private OffsetDateTime occurredAt;
    private String note;                // optional
}
