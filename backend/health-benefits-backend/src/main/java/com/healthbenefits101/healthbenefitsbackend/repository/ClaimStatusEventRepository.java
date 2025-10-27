package com.healthbenefits101.healthbenefitsbackend.repository;

import com.healthbenefits101.healthbenefitsbackend.entity.ClaimStatusEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ClaimStatusEventRepository extends JpaRepository<ClaimStatusEvent, UUID> {
}
