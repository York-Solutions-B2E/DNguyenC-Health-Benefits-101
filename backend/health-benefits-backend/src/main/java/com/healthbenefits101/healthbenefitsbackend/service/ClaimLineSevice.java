package com.healthbenefits101.healthbenefitsbackend.service;

import com.healthbenefits101.healthbenefitsbackend.dto.ClaimLineDto;

import java.util.List;
import java.util.UUID;

public interface ClaimLineSevice {
    ClaimLineDto createClaimLine(ClaimLineDto claimLineDto);

    ClaimLineDto getClaimLineById(UUID claimLineId);

    List<ClaimLineDto> getAllClaimLines();

    ClaimLineDto updateClaimLine(UUID claimLineId, ClaimLineDto updatedClaimLine);

    void deleteClaimLine(UUID claimLineId);
}
