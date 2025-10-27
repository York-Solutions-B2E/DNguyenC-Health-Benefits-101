package com.healthbenefits101.healthbenefitsbackend.repository;

import com.healthbenefits101.healthbenefitsbackend.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface EnrollmentRepository extends JpaRepository<Enrollment, UUID> {
}
