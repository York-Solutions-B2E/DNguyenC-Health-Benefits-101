package com.healthbenefits101.healthbenefitsbackend.mapper;

import com.healthbenefits101.healthbenefitsbackend.dto.EnrollmentDto;
import com.healthbenefits101.healthbenefitsbackend.entity.Enrollment;
import java.util.stream.Collectors;

public class EnrollmentMapper {
    public static EnrollmentDto mapToEnrollmentDto(Enrollment enrollment) {
        return new EnrollmentDto(
                enrollment.getId(),
                enrollment.getMemberId(),
                enrollment.getPlanId(),
                enrollment.getCoverageStart(),
                enrollment.getCoverageEnd(),
                enrollment.getActive(),
                enrollment.getAccumulators() == null ? null :
                        enrollment.getAccumulators().stream()
                                .map(AccumulatorMapper::mapToAccumulatorDto)
                                .collect(Collectors.toList())
        );
    }
    public static Enrollment mapToEnrollment(EnrollmentDto enrollmentDto) {
        return new Enrollment(
                enrollmentDto.getId(),
                enrollmentDto.getMemberId(),
                enrollmentDto.getPlanId(),
                enrollmentDto.getCoverageStart(),
                enrollmentDto.getCoverageEnd(),
                enrollmentDto.getActive(),
                enrollmentDto.getAccumulators() == null ? null :
                        enrollmentDto.getAccumulators().stream()
                                .map(AccumulatorMapper::mapToAccumulator)
                                .collect(Collectors.toList())
        );
    }
}
