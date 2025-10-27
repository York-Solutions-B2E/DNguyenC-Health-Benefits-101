package com.healthbenefits101.healthbenefitsbackend.dto;

import com.healthbenefits101.healthbenefitsbackend.entity.Address;
import com.healthbenefits101.healthbenefitsbackend.entity.Enrollment;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MemberDto {
    private UUID id;
    private UUID userId;           // FK -> User
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String email;          // optional profile display
    private String phone;          // optional profile display
    private AddressDto mailingAddress; // optional embedded/owned
    private List<EnrollmentDto> enrollments; // one active for current plan year
}
