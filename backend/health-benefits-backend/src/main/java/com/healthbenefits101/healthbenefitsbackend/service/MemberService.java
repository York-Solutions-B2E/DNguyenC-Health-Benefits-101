package com.healthbenefits101.healthbenefitsbackend.service;

import com.healthbenefits101.healthbenefitsbackend.dto.MemberDto;

import java.util.List;
import java.util.UUID;

public interface MemberService {
    MemberDto createMember(MemberDto memberDto);

    MemberDto getMemberById(UUID memberId);

    List<MemberDto> getAllMembers();

    MemberDto updateMember(UUID memberId, MemberDto updatedMember);

    void deleteMember(UUID memberId);
}
