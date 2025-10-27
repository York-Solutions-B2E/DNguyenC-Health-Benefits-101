package com.healthbenefits101.healthbenefitsbackend.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="users")
public class User {
       private UUID id;
       private String authProvider;     // e.g., "google", "okta"
       private String authSub;          // OIDC subject ("sub"), unique per provider
       private String email;            // from ID token
       private OffsetDateTime createdAt;
       private OffsetDateTime updatedAt;
    }
