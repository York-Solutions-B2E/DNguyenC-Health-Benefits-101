package com.healthbenefits101.healthbenefitsbackend.entity;

import com.healthbenefits101.healthbenefitsbackend.entity.enums.ClaimStatus;
import jakarta.persistence.*;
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
@Entity
@Table(name="claim_status_events")
public class ClaimStatusEvent {
   private UUID id;
   private UUID claimId;
   private ClaimStatus status;
   private OffsetDateTime occurredAt;
   private String note;                // optional
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "claim_id", nullable = false)
    private Claim claim;

    public ClaimStatusEvent(UUID id, UUID claimId, ClaimStatus status, OffsetDateTime occurredAt, String note) {

    }
}