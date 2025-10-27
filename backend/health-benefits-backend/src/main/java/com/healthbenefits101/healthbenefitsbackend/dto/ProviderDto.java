package com.healthbenefits101.healthbenefitsbackend.dto;

import com.healthbenefits101.healthbenefitsbackend.entity.Address;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProviderDto {
    private UUID id;
    private String name;
    private String specialty;
    private Address address;
    private String phone;
}
