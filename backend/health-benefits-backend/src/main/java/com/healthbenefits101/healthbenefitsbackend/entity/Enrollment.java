package com.healthbenefits101.healthbenefitsbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="enrollments")
public class Enrollment {
   private UUID id;
   private UUID memberId;
   private UUID planId;
   private LocalDate coverageStart;
   private LocalDate coverageEnd;
   private Boolean active;
   @OneToMany(mappedBy = "enrollment", cascade = CascadeType.ALL, orphanRemoval = true)
   private List<Accumulator> accumulators =  new ArrayList<>();
   @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    public <R> Enrollment(UUID id, UUID memberId, UUID planId, LocalDate coverageStart, LocalDate coverageEnd, Boolean active, R r) {

    }
}
