package com.healthbenefits101.healthbenefitsbackend.service.impl;

import com.healthbenefits101.healthbenefitsbackend.dto.ClaimDto;
import com.healthbenefits101.healthbenefitsbackend.entity.Claim;
import com.healthbenefits101.healthbenefitsbackend.entity.ClaimLine;
import com.healthbenefits101.healthbenefitsbackend.entity.ClaimStatusEvent;
import com.healthbenefits101.healthbenefitsbackend.exception.ResourceNotFoundException;
import com.healthbenefits101.healthbenefitsbackend.mapper.ClaimLineMapper;
import com.healthbenefits101.healthbenefitsbackend.mapper.ClaimMapper;
import com.healthbenefits101.healthbenefitsbackend.mapper.ClaimStatusEventMapper;
import com.healthbenefits101.healthbenefitsbackend.repository.ClaimRepository;
import com.healthbenefits101.healthbenefitsbackend.service.ClaimService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ClaimServiceImpl implements ClaimService {

    private ClaimRepository claimRepository;


    @Override
    public ClaimDto createClaim(ClaimDto claimDto) {
        Claim claim = ClaimMapper.mapToClaim(claimDto);

        if (claim.getLines() != null) {
            claim.getLines().forEach(claimLine -> claimLine.setClaim(claim));
        }
        if (claim.getStatusHistory() != null) {
            claim.getStatusHistory().forEach(claimStatusEvent -> claimStatusEvent.setClaim(claim));
        }



        Claim savedClaim = claimRepository.save(claim);
        return ClaimMapper.mapToClaimDto(savedClaim);
    }

    @Override
    public ClaimDto getClaimById(UUID claimId) {
        Claim claim = claimRepository.findById(claimId).orElseThrow(() ->
                new ResourceNotFoundException("Claim with id: " + claimId + " not found"));
        return ClaimMapper.mapToClaimDto(claim);
    }

    @Override
    public List<ClaimDto> getAllClaims() {
        List<Claim> claims = claimRepository.findAll();
        return claims.stream()
                .map(ClaimMapper::mapToClaimDto)
                .collect(Collectors.toList());
    }

    @Override
    public ClaimDto updateClaim(UUID claimId, ClaimDto updatedClaim) {

        Claim claim = claimRepository.findById(claimId).orElseThrow(
                () -> new ResourceNotFoundException("Claim with id: " + claimId + " not found")
        );

        claim.setId(updatedClaim.getId());
        claim.setClaimNumber(updatedClaim.getClaimNumber());
        claim.setMemberId(updatedClaim.getMemberId());
        claim.setProviderId(updatedClaim.getProviderId());
        claim.setServiceStartDate(updatedClaim.getServiceStartDate());
        claim.setServiceEndDate(updatedClaim.getServiceEndDate());
        claim.setReceivedDate(updatedClaim.getReceivedDate());
        claim.setStatus(updatedClaim.getStatus());
        claim.setTotalBilled(updatedClaim.getTotalBilled());
        claim.setTotalAllowed(updatedClaim.getTotalAllowed());
        claim.setTotalPlanPaid(updatedClaim.getTotalPlanPaid());
        claim.setTotalMemberResponsibility(updatedClaim.getTotalMemberResponsibility());
        claim.setUpdatedAt(updatedClaim.getUpdatedAt());

        List<ClaimLine> newLines =
                updatedClaim.getLines() == null ? null :
                        updatedClaim.getLines().stream()
                                .map(ClaimLineMapper::mapToClaimLine)
                                .peek(line -> line.setClaim(claim))
                                .collect(Collectors.toList());
        claim.setLines(newLines);

        List<ClaimStatusEvent> newEvents =
                updatedClaim.getStatusHistory() == null ? null :
                        updatedClaim.getStatusHistory().stream()
                                .map(ClaimStatusEventMapper::mapToClaimStatusEvent)
                .peek(event -> event.setClaim(claim))
                                .collect(Collectors.toList());
        claim.setStatusHistory(newEvents);

        Claim saved =  claimRepository.save(claim);
        return ClaimMapper.mapToClaimDto(saved);
    }

    @Override
    public void deleteClaim(UUID claimId) {

        Claim claim = claimRepository.findById(claimId).orElseThrow(
                () -> new ResourceNotFoundException("Claim with id: " + claimId + " not found")
        );
        claimRepository.deleteById(claimId);

    }
}
