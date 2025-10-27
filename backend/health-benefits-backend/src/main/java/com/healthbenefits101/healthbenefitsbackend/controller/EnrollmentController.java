package com.healthbenefits101.healthbenefitsbackend.controller;


import com.healthbenefits101.healthbenefitsbackend.dto.EnrollmentDto;
import com.healthbenefits101.healthbenefitsbackend.service.EnrollmentService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping
public class EnrollmentController {

    private EnrollmentService enrollmentService;

    // Build Add Employee REST API
    @PostMapping
    public ResponseEntity<EnrollmentDto> createEnrollment(@RequestBody EnrollmentDto enrollmentDto) {
        EnrollmentDto savedEnrollment = enrollmentService.createEnrollment(enrollmentDto);
        return new ResponseEntity<>(savedEnrollment, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<EnrollmentDto> getEnrollmentById(@PathVariable("id") UUID id) {
        EnrollmentDto enrollmentDto = enrollmentService.getEnrollmentById(id);
        return ResponseEntity.ok(enrollmentDto);
    }

    @GetMapping
    public ResponseEntity<List<EnrollmentDto>> getAllEnrollments() {
        List<EnrollmentDto> enrollments = enrollmentService.getAllEnrollments();
        return ResponseEntity.ok(enrollments);
    }

    @PutMapping("{id}")

    public ResponseEntity<EnrollmentDto> updateEnrollment(@PathVariable("id") UUID id, @RequestBody EnrollmentDto updatedEnrollment) {
        EnrollmentDto enrollmentDto = enrollmentService.updateEnrollment(id, updatedEnrollment);
        return ResponseEntity.ok(enrollmentDto);
    }
}

