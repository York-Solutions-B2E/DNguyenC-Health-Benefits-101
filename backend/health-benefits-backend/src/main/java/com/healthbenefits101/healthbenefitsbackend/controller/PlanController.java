package com.healthbenefits101.healthbenefitsbackend.controller;


import com.healthbenefits101.healthbenefitsbackend.dto.PlanDto;
import com.healthbenefits101.healthbenefitsbackend.service.PlanService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping
public class PlanController {
    private PlanService planService;

    // Build Add Employee REST API
    @PostMapping
    public ResponseEntity<PlanDto> createPlan(@RequestBody PlanDto planDto) {
        PlanDto savedPlan = planService.createPlan(planDto);
        return new ResponseEntity<>(savedPlan, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<PlanDto> getPlanById(@PathVariable("id") UUID id) {
        PlanDto planDto = planService.getPlanById(id);
        return ResponseEntity.ok(planDto);
    }

    @GetMapping
    public ResponseEntity<List<PlanDto>> getAllPlans() {
        List<PlanDto> plans = planService.getAllPlans();
        return ResponseEntity.ok(plans);
    }

    @PutMapping("{id}")

    public ResponseEntity<PlanDto> updatePlan(@PathVariable("id") UUID id, @RequestBody PlanDto updatedPlan) {
        PlanDto planDto = planService.updatePlan(id, updatedPlan);
        return ResponseEntity.ok(planDto);
    }
}

