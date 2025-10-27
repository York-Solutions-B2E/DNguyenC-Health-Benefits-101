package com.healthbenefits101.healthbenefitsbackend.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Address {
   private String line1;
   private String line2;
   private String city;
   private String state;
   private String postalCode;
}