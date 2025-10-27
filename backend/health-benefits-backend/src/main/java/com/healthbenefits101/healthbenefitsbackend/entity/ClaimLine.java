package com.healthbenefits101.healthbenefitsbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="claim_lines")
public class ClaimLine {
   private UUID id;
   private UUID claimId;
   private Integer lineNumber;         // 1..n
   private String cptCode;             // e.g., "99213"
   private String description;
   private BigDecimal billedAmount;
   private BigDecimal allowedAmount;
   private BigDecimal deductibleApplied;
   private BigDecimal copayApplied;
   private BigDecimal coinsuranceApplied;
   private BigDecimal planPaid;
   private BigDecimal memberResponsibility;
   @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "claim_id", nullable = false)
    private Claim claim;

    public ClaimLine(UUID id, UUID claimId, Integer lineNumber, String cptCode, String description, BigDecimal billedAmount, BigDecimal allowedAmount, BigDecimal deductibleApplied, BigDecimal copayApplied, BigDecimal coinsuranceApplied, BigDecimal planPaid, BigDecimal memberResponsibility) {


    }
}