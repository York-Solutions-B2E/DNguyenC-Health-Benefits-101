package com.healthbenefits101.healthbenefitsbackend.service;

import com.healthbenefits101.healthbenefitsbackend.dto.ClaimDto;

import java.util.List;
import java.util.UUID;

public interface ClaimService {
    ClaimDto createClaim(ClaimDto claimDto);

    ClaimDto getClaimById(UUID claimId);

    List<ClaimDto> getAllClaims();

    ClaimDto updateClaim(UUID claimId, ClaimDto updatedClaim);

    void deleteClaim(UUID claimId);
}
