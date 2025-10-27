package com.healthbenefits101.healthbenefitsbackend.service;

import com.healthbenefits101.healthbenefitsbackend.dto.AccumulatorDto;
import com.healthbenefits101.healthbenefitsbackend.dto.EnrollmentDto;

import java.util.List;
import java.util.UUID;

public interface EnrollmentService {
    EnrollmentDto createEnrollment(EnrollmentDto enrollmentDto);

    EnrollmentDto getEnrollmentById(UUID enrollmentId);

    List<EnrollmentDto> getAllEnrollments();

    EnrollmentDto updateEnrollment(UUID enrollmentId, EnrollmentDto updatedEnrollment);

    void deleteEnrollment(UUID enrollmentId);

}
