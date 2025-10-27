package com.healthbenefits101.healthbenefitsbackend.mapper;

import com.healthbenefits101.healthbenefitsbackend.dto.ClaimLineDto;
import com.healthbenefits101.healthbenefitsbackend.entity.ClaimLine;

public class ClaimLineMapper {

    public static ClaimLineDto mapToClaimLineDto(ClaimLine claimLine) {
        return new ClaimLineDto(
                claimLine.getId(),
                claimLine.getClaimId(),
                claimLine.getLineNumber(),
                claimLine.getCptCode(),
                claimLine.getDescription(),
                claimLine.getBilledAmount(),
                claimLine.getAllowedAmount(),
                claimLine.getDeductibleApplied(),
                claimLine.getCopayApplied(),
                claimLine.getCoinsuranceApplied(),
                claimLine.getPlanPaid(),
                claimLine.getMemberResponsibility()
        );

    }

    public static ClaimLine mapToClaimLine(ClaimLineDto claimLineDto) {
        return new ClaimLine(
                claimLineDto.getId(),
                claimLineDto.getClaimId(),
                claimLineDto.getLineNumber(),
                claimLineDto.getCptCode(),
                claimLineDto.getDescription(),
                claimLineDto.getBilledAmount(),
                claimLineDto.getAllowedAmount(),
                claimLineDto.getDeductibleApplied(),
                claimLineDto.getCopayApplied(),
                claimLineDto.getCoinsuranceApplied(),
                claimLineDto.getPlanPaid(),
                claimLineDto.getMemberResponsibility()

        );
    }
}
