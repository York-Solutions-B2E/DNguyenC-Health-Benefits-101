package com.healthbenefits101.healthbenefitsbackend.service.impl;

import com.healthbenefits101.healthbenefitsbackend.dto.MemberDto;
import com.healthbenefits101.healthbenefitsbackend.entity.Address;
import com.healthbenefits101.healthbenefitsbackend.entity.Enrollment;
import com.healthbenefits101.healthbenefitsbackend.entity.Member;
import com.healthbenefits101.healthbenefitsbackend.exception.ResourceNotFoundException;
import com.healthbenefits101.healthbenefitsbackend.mapper.EnrollmentMapper;
import com.healthbenefits101.healthbenefitsbackend.mapper.MemberMapper;
import com.healthbenefits101.healthbenefitsbackend.repository.MemberRepository;
import com.healthbenefits101.healthbenefitsbackend.service.MemberService;
import lombok.AllArgsConstructor;
import lombok.Builder;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;



@Service
@AllArgsConstructor
public class MemberServiceImpl implements MemberService {

    private MemberRepository memberRepository;
    @Override
    @Builder
    public MemberDto createMember(MemberDto memberDto) {
        Member member = MemberMapper.mapToMember(memberDto);
        member.setEmail(memberDto.getEmail());
        member.setFirstName(memberDto.getFirstName());
        member.setLastName(memberDto.getLastName());

        if (member.getEnrollments() != null) {
            member.getEnrollments().forEach(enrollment -> enrollment.setMember(member));
        }
        if (memberDto.getMailingAddress() != null) {
            Address address = Address.builder().build();
            address.setLine1(memberDto.getMailingAddress().getLine1());
            address.setLine2(memberDto.getMailingAddress().getLine2());
            address.setCity(memberDto.getMailingAddress().getCity());
            address.setState(memberDto.getMailingAddress().getState());
            address.setPostalCode(memberDto.getMailingAddress().getPostalCode());

        }

        Member savedMember = memberRepository.save(member);
        return MemberMapper.mapToMemberDto(savedMember);
    }

    @Override
    public MemberDto getMemberById(UUID memberId) {
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Member with id: " + memberId + " not found"));
        return MemberMapper.mapToMemberDto(member);
    }

    @Override
    public List<MemberDto> getAllMembers() {
        List<Member> members = memberRepository.findAll();
        return members.stream()
                .map(MemberMapper::mapToMemberDto)
                .collect(Collectors.toList());
    }

    @Override
    public MemberDto updateMember(UUID memberId, MemberDto updatedMember) {
        Member member = memberRepository.findById(memberId).orElseThrow(
                () -> new ResourceNotFoundException("Member with id: " + memberId + " not found")
        );
        member.setId(updatedMember.getId());
        member.setUserId(updatedMember.getUserId());
        member.setFirstName(updatedMember.getFirstName());
        member.setLastName(updatedMember.getLastName());
        member.setDateOfBirth(updatedMember.getDateOfBirth());
        member.setEmail(updatedMember.getEmail());
        member.setPhone(updatedMember.getPhone());

        List<Enrollment> newEnrollments = updatedMember.getEnrollments() == null ? null :
                updatedMember.getEnrollments().stream()
                        .map(EnrollmentMapper::mapToEnrollment)
                        .peek(enrollment -> enrollment.setMember(member))
                        .collect(Collectors.toList());

        if (updatedMember.getMailingAddress() != null) {
            Address address = Address.builder().build();
            address.setLine1(updatedMember.getMailingAddress().getLine1());
            address.setLine2(updatedMember.getMailingAddress().getLine2());
            address.setCity(updatedMember.getMailingAddress().getCity());
            address.setState(updatedMember.getMailingAddress().getState());
            address.setPostalCode(updatedMember.getMailingAddress().getPostalCode());


            member.setEnrollments(newEnrollments);
            member.setUpdatedAt(OffsetDateTime.now());

            Member updatedMemberObj = memberRepository.save(member);
            return MemberMapper.mapToMemberDto(updatedMemberObj);
        }
        return updatedMember;
    }
            @Override
            public void deleteMember (UUID memberId){

            Member member1 = memberRepository.findById(memberId).orElseThrow(
                    () -> new ResourceNotFoundException("Member was not found with given id" + memberId)
            );
            memberRepository.deleteById(memberId);
        }
        }

