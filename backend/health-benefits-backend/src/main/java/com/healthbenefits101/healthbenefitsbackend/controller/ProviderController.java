package com.healthbenefits101.healthbenefitsbackend.controller;


import com.healthbenefits101.healthbenefitsbackend.dto.ProviderDto;
import com.healthbenefits101.healthbenefitsbackend.service.ProviderService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping
public class ProviderController {

    private ProviderService providerService;

    // Build Add Employee REST API
    @PostMapping
    public ResponseEntity<ProviderDto> createProvider(@RequestBody ProviderDto providerDto) {
        ProviderDto savedProvider = providerService.createProvider(providerDto);
        return new ResponseEntity<>(savedProvider, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<ProviderDto> getProviderById(@PathVariable("id") UUID id) {
        ProviderDto providerDto = providerService.getProviderById(id);
        return ResponseEntity.ok(providerDto);
    }

    @GetMapping
    public ResponseEntity<List<ProviderDto>> getAllProviders() {
        List<ProviderDto> providers = providerService.getAllProviders();
        return ResponseEntity.ok(providers);
    }

    @PutMapping("{id}")

    public ResponseEntity<ProviderDto> updateProvider(@PathVariable("id") UUID id, @RequestBody ProviderDto updatedProvider) {
        ProviderDto providerDto = providerService.updateProvider(id, updatedProvider);
        return ResponseEntity.ok(providerDto);
    }
}

