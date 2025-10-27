package com.healthbenefits101.healthbenefitsbackend.service;

import com.healthbenefits101.healthbenefitsbackend.dto.ProviderDto;

import java.util.List;
import java.util.UUID;

public interface ProviderService {
    ProviderDto createProvider(ProviderDto providerDto);

    ProviderDto getProviderById(UUID providerId);

    List<ProviderDto> getAllProviders();

    ProviderDto updateProvider(UUID providerId, ProviderDto updatedProvider);

    void deleteProvider(UUID providerId);
}
