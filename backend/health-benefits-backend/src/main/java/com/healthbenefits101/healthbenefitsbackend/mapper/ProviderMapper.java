package com.healthbenefits101.healthbenefitsbackend.mapper;

import com.healthbenefits101.healthbenefitsbackend.dto.ProviderDto;
import com.healthbenefits101.healthbenefitsbackend.entity.Provider;

public class ProviderMapper {
    public static ProviderDto mapToProviderDto(Provider provider) {
        return new ProviderDto(
                provider.getId(),
                provider.getName(),
                provider.getSpecialty(),
                provider.getAddress(),
                provider.getPhone()
        );
    }
    public static Provider mapToProvider(ProviderDto providerDto) {
        return new Provider(
                providerDto.getId(),
                providerDto.getName(),
                providerDto.getSpecialty(),
                providerDto.getAddress(),
                providerDto.getPhone()
        );
    }
}
