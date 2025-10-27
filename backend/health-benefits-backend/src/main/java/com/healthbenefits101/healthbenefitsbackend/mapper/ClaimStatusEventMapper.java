package com.healthbenefits101.healthbenefitsbackend.mapper;

import com.healthbenefits101.healthbenefitsbackend.dto.ClaimStatusEventDto;
import com.healthbenefits101.healthbenefitsbackend.entity.ClaimStatusEvent;

public class ClaimStatusEventMapper {
    public static ClaimStatusEventDto mapToClaimStatusEventDto(ClaimStatusEvent claimStatusEvent) {
        return new ClaimStatusEventDto(
                claimStatusEvent.getId(),
                claimStatusEvent.getClaimId(),
                claimStatusEvent.getStatus(),
                claimStatusEvent.getOccurredAt(),
                claimStatusEvent.getNote()
        );

    }
    public static ClaimStatusEvent mapToClaimStatusEvent(ClaimStatusEventDto claimStatusEventDto) {
        return new ClaimStatusEvent(
                claimStatusEventDto.getId(),
                claimStatusEventDto.getClaimId(),
                claimStatusEventDto.getStatus(),
                claimStatusEventDto.getOccurredAt(),
                claimStatusEventDto.getNote()
        );
    }
}
