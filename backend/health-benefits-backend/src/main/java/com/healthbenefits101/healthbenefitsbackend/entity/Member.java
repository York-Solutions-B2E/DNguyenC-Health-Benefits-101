package com.healthbenefits101.healthbenefitsbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="members")
public class Member {
   private UUID id;
   private UUID userId;           // FK -> User
   private String firstName;
   private String lastName;
   private LocalDate dateOfBirth;
   private String email;          // optional profile display
   private String phone;          // optional profile display
    @Embedded
   private Address mailingAddress; // optional embedded/owned
    @OneToMany(mappedBy = "member", cascade = CascadeType.ALL, orphanRemoval = true)
   private List<Enrollment> enrollments; // one active for current plan year

    public void setUpdatedAt(OffsetDateTime now) {

    }
}
