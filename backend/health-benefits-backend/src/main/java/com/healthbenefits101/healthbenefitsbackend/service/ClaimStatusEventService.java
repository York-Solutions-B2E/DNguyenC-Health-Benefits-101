package com.healthbenefits101.healthbenefitsbackend.service;

import com.healthbenefits101.healthbenefitsbackend.dto.ClaimStatusEventDto;

import java.util.List;
import java.util.UUID;

public interface ClaimStatusEventService {
    ClaimStatusEventDto createClaimStatusEvent(ClaimStatusEventDto claimStatusEventDto);

    ClaimStatusEventDto getClaimStatusEventById(UUID claimStatusEventId);

    List<ClaimStatusEventDto> getAllClaimStatusEvents();

    ClaimStatusEventDto updateClaimStatusEvent(UUID claimStatusEventId, ClaimStatusEventDto updatedClaimStatusEvent);

    void deleteClaimStatusEvent(UUID claimStatusEventId);
}
