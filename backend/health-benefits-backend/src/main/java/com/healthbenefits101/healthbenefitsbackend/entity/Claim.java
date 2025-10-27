package com.healthbenefits101.healthbenefitsbackend.entity;

import com.healthbenefits101.healthbenefitsbackend.entity.enums.ClaimStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="claims")
public class Claim {
   private UUID id;
   private String claimNumber;         // human-friendly key for UI
   private UUID memberId;
   private UUID providerId;
   private LocalDate serviceStartDate;
   private LocalDate serviceEndDate;
   private LocalDate receivedDate;
   private ClaimStatus status;
   private BigDecimal totalBilled;
   private BigDecimal totalAllowed;
   private BigDecimal totalPlanPaid;
   private BigDecimal totalMemberResponsibility;
   @OneToMany(mappedBy = "claim", cascade = CascadeType.ALL, orphanRemoval = true)
   private List<ClaimLine> lines =new ArrayList<>();
   @OneToMany(mappedBy = "claim" , cascade = CascadeType.ALL, orphanRemoval = true)
   private List<ClaimStatusEvent> statusHistory = new ArrayList<>();
   private OffsetDateTime updatedAt;
}
