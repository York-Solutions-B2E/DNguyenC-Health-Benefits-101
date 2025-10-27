package com.healthbenefits101.healthbenefitsbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AddressDto {
    private String line1;
    private String line2;
    private String city;
    private String state;
    private String postalCode;
}
