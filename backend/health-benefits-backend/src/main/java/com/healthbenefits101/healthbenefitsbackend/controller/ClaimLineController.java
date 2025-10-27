package com.healthbenefits101.healthbenefitsbackend.controller;


import com.healthbenefits101.healthbenefitsbackend.dto.ClaimLineDto;
import com.healthbenefits101.healthbenefitsbackend.service.ClaimLineSevice;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping
public class ClaimLineController {

    private ClaimLineSevice claimLineService;

    // Build Add Employee REST API
    @PostMapping
    public ResponseEntity<ClaimLineDto> createClaimLine(@RequestBody ClaimLineDto claimLineDto) {
        ClaimLineDto savedClaimLine = claimLineService.createClaimLine(claimLineDto);
        return new ResponseEntity<>(savedClaimLine, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<ClaimLineDto> getClaimLineById(@PathVariable("id") UUID id) {
        ClaimLineDto claimLineDto = claimLineService.getClaimLineById(id);
        return ResponseEntity.ok(claimLineDto);
    }

    @GetMapping
    public ResponseEntity<List<ClaimLineDto>> getAllClaimLines() {
        List<ClaimLineDto> claimLines = claimLineService.getAllClaimLines();
        return ResponseEntity.ok(claimLines);
    }

    @PutMapping("{id}")

    public ResponseEntity<ClaimLineDto> updateClaimLine(@PathVariable("id") UUID id, @RequestBody ClaimLineDto updatedClaimLine) {
        ClaimLineDto claimLineDto = claimLineService.updateClaimLine(id, updatedClaimLine);
        return ResponseEntity.ok(claimLineDto);
    }
}

