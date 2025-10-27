package com.healthbenefits101.healthbenefitsbackend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="providers")
public class Provider {
   private UUID id;
   private String name;
   private String specialty;
   private Address address;
   private String phone;
}
