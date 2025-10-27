package com.healthbenefits101.healthbenefitsbackend.service.impl;

import com.healthbenefits101.healthbenefitsbackend.dto.ClaimLineDto;
import com.healthbenefits101.healthbenefitsbackend.entity.ClaimLine;
import com.healthbenefits101.healthbenefitsbackend.exception.ResourceNotFoundException;
import com.healthbenefits101.healthbenefitsbackend.mapper.AccumulatorMapper;
import com.healthbenefits101.healthbenefitsbackend.mapper.ClaimLineMapper;
import com.healthbenefits101.healthbenefitsbackend.repository.ClaimLineRepository;
import com.healthbenefits101.healthbenefitsbackend.service.ClaimLineSevice;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ClaimLineServiceImpl implements ClaimLineSevice {

    private ClaimLineRepository claimLineRepository;


    @Override
    public ClaimLineDto createClaimLine(ClaimLineDto claimLineDto) {
        ClaimLine claimLine = ClaimLineMapper.mapToClaimLine(claimLineDto);
        ClaimLine savedClaimLine = claimLineRepository.save(claimLine);
        return ClaimLineMapper.mapToClaimLineDto(savedClaimLine);
    }

    @Override
    public ClaimLineDto getClaimLineById(UUID claimLineId) {
        ClaimLine claimLine = claimLineRepository.findById(claimLineId).orElseThrow(
                () ->
                        new ResourceNotFoundException("Claim line with id: " + claimLineId + " not found"));
        return ClaimLineMapper.mapToClaimLineDto(claimLine);

    }

    @Override
    public List<ClaimLineDto> getAllClaimLines() {
        List<ClaimLine> claimLines = claimLineRepository.findAll();
        return claimLines.stream()
                .map(ClaimLineMapper::mapToClaimLineDto)
                .collect(Collectors.toList());
    }

    @Override
    public ClaimLineDto updateClaimLine(UUID claimLineId, ClaimLineDto updatedClaimLine) {

        ClaimLine claimLine = claimLineRepository.findById(claimLineId).orElseThrow(
                () -> new ResourceNotFoundException("Claim line with id: " + claimLineId + " not found")
        );

        claimLine.setId(updatedClaimLine.getId());
        claimLine.setClaimId(updatedClaimLine.getClaimId());
        claimLine.setLineNumber(updatedClaimLine.getLineNumber());
        claimLine.setCptCode(updatedClaimLine.getCptCode());
        claimLine.setDescription(updatedClaimLine.getDescription());
        claimLine.setBilledAmount(updatedClaimLine.getBilledAmount());
        claimLine.setAllowedAmount(updatedClaimLine.getAllowedAmount());
        claimLine.setDeductibleApplied(updatedClaimLine.getDeductibleApplied());
        claimLine.setCopayApplied(updatedClaimLine.getCopayApplied());
        claimLine.setCoinsuranceApplied(updatedClaimLine.getCoinsuranceApplied());
        claimLine.setPlanPaid(updatedClaimLine.getPlanPaid());
        claimLine.setMemberResponsibility(updatedClaimLine.getMemberResponsibility());

        ClaimLine updatedClaimLineObj = claimLineRepository.save(claimLine);
        return ClaimLineMapper.mapToClaimLineDto(updatedClaimLineObj);
    }

    @Override
    public void deleteClaimLine(UUID claimLineId) {

        ClaimLine claimLine = claimLineRepository.findById(claimLineId).orElseThrow(
                () -> new ResourceNotFoundException("Claim line with id: " + claimLineId + " not found")
        );
        claimLineRepository.deleteById(claimLineId);

    }
}
