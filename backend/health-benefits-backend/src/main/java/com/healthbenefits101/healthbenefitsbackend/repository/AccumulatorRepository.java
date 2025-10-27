package com.healthbenefits101.healthbenefitsbackend.repository;

import com.healthbenefits101.healthbenefitsbackend.entity.Accumulator;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AccumulatorRepository extends JpaRepository<Accumulator, UUID> {
}
