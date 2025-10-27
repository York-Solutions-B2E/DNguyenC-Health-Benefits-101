package com.healthbenefits101.healthbenefitsbackend.mapper;

import com.healthbenefits101.healthbenefitsbackend.dto.AddressDto;
import com.healthbenefits101.healthbenefitsbackend.dto.MemberDto;
import com.healthbenefits101.healthbenefitsbackend.entity.Address;
import com.healthbenefits101.healthbenefitsbackend.entity.Member;
import com.healthbenefits101.healthbenefitsbackend.entity.Enrollment;
import com.healthbenefits101.healthbenefitsbackend.mapper.EnrollmentMapper;
import com.healthbenefits101.healthbenefitsbackend.dto.EnrollmentDto;
import java.util.stream.Collectors;

public class MemberMapper {
    public static MemberDto mapToMemberDto(Member member) {
        return new MemberDto(
                member.getId(),
                member.getUserId(),
                member.getFirstName(),
                member.getLastName(),
                member.getDateOfBirth(),
                member.getEmail(),
                member.getPhone(),
                member.getMailingAddress() == null ? null :
                        AddressDto.builder()
                                        .line1(member.getMailingAddress().getLine1())
                                                .line2(member.getMailingAddress().getLine2())
                                                        .city(member.getMailingAddress().getCity())
                                                                .state(member.getMailingAddress().getState())
                                                                        .postalCode(member.getMailingAddress().getPostalCode())
                                                                                .build(),




                member.getEnrollments() == null ? null :
                        member.getEnrollments().stream()
                                .map(EnrollmentMapper::mapToEnrollmentDto)
                                .collect(Collectors.toList())
        );
    }
    public static Member mapToMember(MemberDto memberDto) {
        return new Member(
                memberDto.getId(),
                memberDto.getUserId(),
                memberDto.getFirstName(),
                memberDto.getLastName(),
                memberDto.getDateOfBirth(),
                memberDto.getEmail(),
                memberDto.getPhone(),
                memberDto.getMailingAddress() == null ? null :
                        new Address(
                                memberDto.getMailingAddress().getLine1(),
                                memberDto.getMailingAddress().getLine2(),
                                memberDto.getMailingAddress().getCity(),
                                memberDto.getMailingAddress().getState(),
                                memberDto.getMailingAddress().getPostalCode()
                        ),
                memberDto.getEnrollments() == null ? null :
                        memberDto.getEnrollments().stream()
                                .map(EnrollmentMapper::mapToEnrollment)
                                .collect(Collectors.toList())
        );

    }
}
