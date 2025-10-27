package com.healthbenefits101.healthbenefitsbackend.service.impl;

import com.healthbenefits101.healthbenefitsbackend.dto.ProviderDto;
import com.healthbenefits101.healthbenefitsbackend.entity.Provider;
import com.healthbenefits101.healthbenefitsbackend.exception.ResourceNotFoundException;
import com.healthbenefits101.healthbenefitsbackend.mapper.ProviderMapper;
import com.healthbenefits101.healthbenefitsbackend.repository.ProviderRepository;
import com.healthbenefits101.healthbenefitsbackend.service.ProviderService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ProviderServiceImpl implements ProviderService {

    private ProviderRepository providerRepository;
    @Override
    public ProviderDto createProvider(ProviderDto providerDto) {
        Provider provider = ProviderMapper.mapToProvider(providerDto);
        Provider savedProvider = providerRepository.save(provider);
        return ProviderMapper.mapToProviderDto(savedProvider);
    }

    @Override
    public ProviderDto getProviderById(UUID providerId) {
        Provider provider = providerRepository.findById(providerId)
                .orElseThrow(() -> new ResourceNotFoundException("Provider not found with id: " + providerId));
        return ProviderMapper.mapToProviderDto(provider);
    }

    @Override
    public List<ProviderDto> getAllProviders() {
        List<Provider> providers = providerRepository.findAll();
        return providers.stream()
                .map(ProviderMapper::mapToProviderDto)
                .collect(Collectors.toList());
    }

    @Override
    public ProviderDto updateProvider(UUID providerId, ProviderDto updatedProvider) {

        Provider provider = providerRepository.findById(providerId).orElseThrow(
                () -> new ResourceNotFoundException("Provider not found with id: " + providerId)
        );
        provider.setId(providerId);
        provider.setName(updatedProvider.getName());
        provider.setSpecialty(updatedProvider.getSpecialty());
        provider.setAddress(updatedProvider.getAddress());
        provider.setPhone(updatedProvider.getPhone());

        Provider updatedProviderObj = providerRepository.save(provider);
        return ProviderMapper.mapToProviderDto(updatedProviderObj);
    }

    @Override
    public void deleteProvider(UUID providerId) {
        Provider provider = providerRepository.findById(providerId).orElseThrow(
                () -> new ResourceNotFoundException("Provider not found with id: " + providerId)
        );
        providerRepository.deleteById(providerId);

    }
}
