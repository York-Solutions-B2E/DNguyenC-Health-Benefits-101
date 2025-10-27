package com.healthbenefits101.healthbenefitsbackend.mapper;

import com.healthbenefits101.healthbenefitsbackend.dto.ClaimDto;
import com.healthbenefits101.healthbenefitsbackend.entity.Claim;
import java.util.stream.Collectors;


public class ClaimMapper {

    public static ClaimDto mapToClaimDto(Claim claim) {
        return new ClaimDto(
                claim.getId(),
                claim.getClaimNumber(),
                claim.getMemberId(),
                claim.getProviderId(),
                claim.getServiceStartDate(),
                claim.getServiceEndDate(),
                claim.getReceivedDate(),
                claim.getStatus(),
                claim.getTotalBilled(),
                claim.getTotalAllowed(),
                claim.getTotalPlanPaid(),
                claim.getTotalMemberResponsibility(),
                claim.getLines() == null ? null :
                        claim.getLines().stream()
                                        .map(ClaimLineMapper::mapToClaimLineDto)
                                                .collect(Collectors.toList()),
                claim.getStatusHistory() == null ? null :
                        claim.getStatusHistory().stream()
                                        .map(ClaimStatusEventMapper::mapToClaimStatusEventDto)
                                                .collect(Collectors.toList()),
                claim.getUpdatedAt()
        );
    }

    public static Claim mapToClaim(ClaimDto claimDto) {
        return new Claim(
                claimDto.getId(),
                claimDto.getClaimNumber(),
                claimDto.getMemberId(),
                claimDto.getProviderId(),
                claimDto.getServiceStartDate(),
                claimDto.getServiceEndDate(),
                claimDto.getReceivedDate(),
                claimDto.getStatus(),
                claimDto.getTotalBilled(),
                claimDto.getTotalAllowed(),
                claimDto.getTotalPlanPaid(),
                claimDto.getTotalMemberResponsibility(),
                claimDto.getLines() == null ? null :
                        claimDto.getLines().stream()
                                        .map(ClaimLineMapper::mapToClaimLine)
                                                .collect(Collectors.toList()),
                claimDto.getStatusHistory() == null ? null:
                        claimDto.getStatusHistory().stream()
                                        .map(ClaimStatusEventMapper::mapToClaimStatusEvent)
                                                .collect(Collectors.toList()),
                claimDto.getUpdatedAt()
        );
    }
}
