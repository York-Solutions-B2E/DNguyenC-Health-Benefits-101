package com.healthbenefits101.healthbenefitsbackend.repository;

import com.healthbenefits101.healthbenefitsbackend.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface MemberRepository extends JpaRepository<Member, UUID> {
}
