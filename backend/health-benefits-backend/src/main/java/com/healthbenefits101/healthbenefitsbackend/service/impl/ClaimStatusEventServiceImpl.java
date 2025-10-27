package com.healthbenefits101.healthbenefitsbackend.service.impl;

import com.healthbenefits101.healthbenefitsbackend.dto.ClaimStatusEventDto;
import com.healthbenefits101.healthbenefitsbackend.entity.ClaimStatusEvent;
import com.healthbenefits101.healthbenefitsbackend.exception.ResourceNotFoundException;
import com.healthbenefits101.healthbenefitsbackend.mapper.ClaimStatusEventMapper;
import com.healthbenefits101.healthbenefitsbackend.repository.ClaimStatusEventRepository;
import com.healthbenefits101.healthbenefitsbackend.service.ClaimStatusEventService;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
public class ClaimStatusEventServiceImpl implements ClaimStatusEventService {

    private ClaimStatusEventRepository claimStatusEventRepository;

    @Override
    public ClaimStatusEventDto createClaimStatusEvent(ClaimStatusEventDto claimStatusEventDto) {
        ClaimStatusEvent claimStatusEvent = ClaimStatusEventMapper.mapToClaimStatusEvent(claimStatusEventDto);
        ClaimStatusEvent savedClaimStatusEvent = claimStatusEventRepository.save(claimStatusEvent);
        return ClaimStatusEventMapper.mapToClaimStatusEventDto(savedClaimStatusEvent);
    }

    @Override
    public ClaimStatusEventDto getClaimStatusEventById(UUID claimStatusEventId) {
        ClaimStatusEvent claimStatusEvent = claimStatusEventRepository.findById(claimStatusEventId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("ClaimStatusEvent with id: " + claimStatusEventId + " not found"));
        return ClaimStatusEventMapper.mapToClaimStatusEventDto(claimStatusEvent);
    }

    @Override
    public List<ClaimStatusEventDto> getAllClaimStatusEvents() {
        List<ClaimStatusEvent> claimStatusEvents = claimStatusEventRepository.findAll();
        return claimStatusEvents.stream()
                .map(ClaimStatusEventMapper::mapToClaimStatusEventDto)
                .collect(Collectors.toList());
    }

    @Override
    public ClaimStatusEventDto updateClaimStatusEvent(UUID claimStatusEventId, ClaimStatusEventDto updatedClaimStatusEvent) {
        ClaimStatusEvent claimStatusEvent = claimStatusEventRepository.findById(claimStatusEventId).orElseThrow(
                ()  -> new ResourceNotFoundException("ClaimStatusEvent with id: " + claimStatusEventId + " not found")
        );

        claimStatusEvent.setId(updatedClaimStatusEvent.getId());
        claimStatusEvent.setClaimId(updatedClaimStatusEvent.getClaimId());
        claimStatusEvent.setStatus(updatedClaimStatusEvent.getStatus());
        claimStatusEvent.setOccurredAt(updatedClaimStatusEvent.getOccurredAt());
        claimStatusEvent.setNote(updatedClaimStatusEvent.getNote());

        ClaimStatusEvent updatedClaimStatusEventObj = claimStatusEventRepository.save(claimStatusEvent);
        return ClaimStatusEventMapper.mapToClaimStatusEventDto(updatedClaimStatusEventObj);
    }

    @Override
    public void deleteClaimStatusEvent(UUID claimStatusEventId) {

        ClaimStatusEvent claimStatusEvent = claimStatusEventRepository.findById(claimStatusEventId).orElseThrow(
                () -> new ResourceNotFoundException("ClaimStatusEvent with id: " + claimStatusEventId + " not found")
        );
        claimStatusEventRepository.deleteById(claimStatusEventId);

    }
}
