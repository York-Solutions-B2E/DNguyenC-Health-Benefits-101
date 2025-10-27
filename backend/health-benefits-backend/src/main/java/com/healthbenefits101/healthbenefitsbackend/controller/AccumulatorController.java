package com.healthbenefits101.healthbenefitsbackend.controller;


import com.healthbenefits101.healthbenefitsbackend.dto.AccumulatorDto;
import com.healthbenefits101.healthbenefitsbackend.service.AccumulatorService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/api/accumulators")
public class AccumulatorController {


    private AccumulatorService accumulatorService;

    // Build Add Employee REST API
    @PostMapping
    public ResponseEntity<AccumulatorDto> createAccumulator(@RequestBody AccumulatorDto accumulatorDto) {
        AccumulatorDto savedAccumulator = accumulatorService.createAccumulator(accumulatorDto);
        return new ResponseEntity<>(savedAccumulator, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<AccumulatorDto> getAccumulatorById(@PathVariable("id") UUID id) {
        AccumulatorDto accumulatorDto = accumulatorService.getAccumulatorById(id);
        return ResponseEntity.ok(accumulatorDto);
    }

    @GetMapping
    public ResponseEntity<List<AccumulatorDto>> getAllAccumulators() {
        List<AccumulatorDto> accumulators = accumulatorService.getAllAccumulators();
        return ResponseEntity.ok(accumulators);
    }

    @PutMapping("{id}")

    public ResponseEntity<AccumulatorDto> updateAccumulator(@PathVariable("id") UUID id, @RequestBody AccumulatorDto updatedAccumulator) {
        AccumulatorDto accumulatorDto = accumulatorService.updateAccumulator(id, updatedAccumulator);
        return ResponseEntity.ok(accumulatorDto);
    }
}