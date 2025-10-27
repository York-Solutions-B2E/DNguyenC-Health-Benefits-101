package com.healthbenefits101.healthbenefitsbackend.repository;

import com.healthbenefits101.healthbenefitsbackend.entity.Provider;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProviderRepository extends JpaRepository<Provider, UUID> {
}
