package com.healthbenefits101.healthbenefitsbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {
    private UUID id;
    private String authProvider;     // e.g., "google", "okta"
    private String authSub;          // OIDC subject ("sub"), unique per provider
    private String email;            // from ID token
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
}
