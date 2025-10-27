package com.healthbenefits101.healthbenefitsbackend.controller;


import com.healthbenefits101.healthbenefitsbackend.dto.ClaimStatusEventDto;
import com.healthbenefits101.healthbenefitsbackend.service.ClaimStatusEventService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping
public class ClaimStatusEventController {
    private ClaimStatusEventService claimStatusEventService;

    // Build Add Employee REST API
    @PostMapping
    public ResponseEntity<ClaimStatusEventDto> createClaimStatusEvent(@RequestBody ClaimStatusEventDto claimStatusEventDto) {
        ClaimStatusEventDto savedClaimStatusEvent = claimStatusEventService.createClaimStatusEvent(claimStatusEventDto);
        return new ResponseEntity<>(savedClaimStatusEvent, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<ClaimStatusEventDto> getClaimStatusEventById(@PathVariable("id") UUID id) {
        ClaimStatusEventDto claimStatusEventDto = claimStatusEventService.getClaimStatusEventById(id);
        return ResponseEntity.ok(claimStatusEventDto);
    }

    @GetMapping
    public ResponseEntity<List<ClaimStatusEventDto>> getAllClaimStatusEvents() {
        List<ClaimStatusEventDto> claimStatusEvents = claimStatusEventService.getAllClaimStatusEvents();
        return ResponseEntity.ok(claimStatusEvents);
    }

    @PutMapping("{id}")

    public ResponseEntity<ClaimStatusEventDto> updateClaimStatusEvent(@PathVariable("id") UUID id, @RequestBody ClaimStatusEventDto updatedClaimStatusEvent) {
        ClaimStatusEventDto claimStatusEventDto = claimStatusEventService.updateClaimStatusEvent(id, updatedClaimStatusEvent);
        return ResponseEntity.ok(claimStatusEventDto);
    }
}

