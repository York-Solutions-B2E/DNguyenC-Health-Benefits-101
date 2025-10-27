package com.healthbenefits101.healthbenefitsbackend.service.impl;

import com.healthbenefits101.healthbenefitsbackend.dto.AccumulatorDto;
import com.healthbenefits101.healthbenefitsbackend.dto.EnrollmentDto;
import com.healthbenefits101.healthbenefitsbackend.entity.Accumulator;
import com.healthbenefits101.healthbenefitsbackend.entity.Enrollment;
import com.healthbenefits101.healthbenefitsbackend.exception.ResourceNotFoundException;
import com.healthbenefits101.healthbenefitsbackend.mapper.AccumulatorMapper;
import com.healthbenefits101.healthbenefitsbackend.mapper.EnrollmentMapper;
import com.healthbenefits101.healthbenefitsbackend.repository.EnrollmentRepository;
import com.healthbenefits101.healthbenefitsbackend.service.EnrollmentService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private EnrollmentRepository enrollmentRepository;

    @Override
    public EnrollmentDto createEnrollment(EnrollmentDto enrollmentDto) {
        Enrollment enrollment = EnrollmentMapper.mapToEnrollment(enrollmentDto);

        if (enrollment.getAccumulators() != null) {
            enrollment.getAccumulators().forEach(accumulator -> accumulator.setEnrollment(enrollment));
        }

        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);
        return EnrollmentMapper.mapToEnrollmentDto(savedEnrollment);
    }

    @Override
    public EnrollmentDto getEnrollmentById(UUID enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Enrollment with id: " + enrollmentId + " not found"));
        return EnrollmentMapper.mapToEnrollmentDto(enrollment);
    }

    @Override
    public List<EnrollmentDto> getAllEnrollments() {
        List<Enrollment> enrollments = enrollmentRepository.findAll();
        return enrollments.stream()
                .map(EnrollmentMapper::mapToEnrollmentDto)
                .collect(Collectors.toList());
    }

    @Override
    public EnrollmentDto updateEnrollment(UUID enrollmentId, EnrollmentDto updatedEnrollment) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId).orElseThrow(
                () -> new ResourceNotFoundException("Enrollment with id: " + enrollmentId + " not found")
        );

        enrollment.setId(updatedEnrollment.getId());
        enrollment.setMemberId(updatedEnrollment.getMemberId());
        enrollment.setPlanId(updatedEnrollment.getPlanId());
        enrollment.setCoverageStart(updatedEnrollment.getCoverageStart());
        enrollment.setCoverageEnd(updatedEnrollment.getCoverageEnd());
        enrollment.setActive(updatedEnrollment.getActive());

        List<Accumulator> newAccs = updatedEnrollment.getAccumulators() == null ? null :
                updatedEnrollment.getAccumulators().stream().map(AccumulatorMapper::mapToAccumulator)
                        .peek(accumulator -> accumulator.setEnrollment(enrollment))
                        .collect(Collectors.toList());

        enrollment.setAccumulators(newAccs);

        Enrollment updatedEnrollmentObj = enrollmentRepository.save(enrollment);
        return EnrollmentMapper.mapToEnrollmentDto(updatedEnrollmentObj);
    }

    @Override
    public void deleteEnrollment(UUID enrollmentId) {

        Enrollment enrollment = enrollmentRepository.findById(enrollmentId).orElseThrow(
                ()  -> new ResourceNotFoundException("Enrollment with id: " + enrollmentId + " not found")
        );
        enrollmentRepository.deleteById(enrollmentId);

    }
}
