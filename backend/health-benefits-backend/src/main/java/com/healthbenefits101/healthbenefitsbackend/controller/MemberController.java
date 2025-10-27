package com.healthbenefits101.healthbenefitsbackend.controller;


import com.healthbenefits101.healthbenefitsbackend.dto.MemberDto;
import com.healthbenefits101.healthbenefitsbackend.service.MemberService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping
public class MemberController {

    private MemberService memberService;

    // Build Add Employee REST API
    @PostMapping
    public ResponseEntity<MemberDto> createMember(@RequestBody MemberDto memberDto) {
        MemberDto savedMember = memberService.createMember(memberDto);
        return new ResponseEntity<>(savedMember, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<MemberDto> getMemberById(@PathVariable("id") UUID id) {
        MemberDto memberDto = memberService.getMemberById(id);
        return ResponseEntity.ok(memberDto);
    }

    @GetMapping
    public ResponseEntity<List<MemberDto>> getAllMembers() {
        List<MemberDto> members = memberService.getAllMembers();
        return ResponseEntity.ok(members);
    }

    @PutMapping("{id}")

    public ResponseEntity<MemberDto> updateMember(@PathVariable("id") UUID id, @RequestBody MemberDto updatedMember) {
        MemberDto memberDto = memberService.updateMember(id, updatedMember);
        return ResponseEntity.ok(memberDto);
    }
}

