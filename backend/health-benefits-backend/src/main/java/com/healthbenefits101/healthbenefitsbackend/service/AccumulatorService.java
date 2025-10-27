package com.healthbenefits101.healthbenefitsbackend.service;

import com.healthbenefits101.healthbenefitsbackend.dto.AccumulatorDto;

import java.util.List;
import java.util.UUID;

public interface AccumulatorService {
    AccumulatorDto createAccumulator(AccumulatorDto accumulatorDto);

    AccumulatorDto getAccumulatorById(UUID accumulatorId);

    List<AccumulatorDto> getAllAccumulators();

    AccumulatorDto updateAccumulator(UUID accumulatorId, AccumulatorDto updatedAccumulator);

    void deleteAccumulator(UUID accumulatorId);
    
}
