package com.healthbenefits101.healthbenefitsbackend.controller;


import com.healthbenefits101.healthbenefitsbackend.dto.ClaimDto;
import com.healthbenefits101.healthbenefitsbackend.service.ClaimService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping
public class ClaimController {

    private ClaimService claimService;

    // Build Add Employee REST API
    @PostMapping
    public ResponseEntity<ClaimDto> createClaim(@RequestBody ClaimDto claimDto) {
        ClaimDto savedClaim = claimService.createClaim(claimDto);
        return new ResponseEntity<>(savedClaim, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<ClaimDto> getClaimById(@PathVariable("id") UUID id) {
        ClaimDto claimDto = claimService.getClaimById(id);
        return ResponseEntity.ok(claimDto);
    }

    @GetMapping
    public ResponseEntity<List<ClaimDto>> getAllClaims() {
        List<ClaimDto> claims = claimService.getAllClaims();
        return ResponseEntity.ok(claims);
    }

    @PutMapping("{id}")

    public ResponseEntity<ClaimDto> updateClaim(@PathVariable("id") UUID id, @RequestBody ClaimDto updatedClaim) {
        ClaimDto claimDto = claimService.updateClaim(id, updatedClaim);
        return ResponseEntity.ok(claimDto);
    }
}

