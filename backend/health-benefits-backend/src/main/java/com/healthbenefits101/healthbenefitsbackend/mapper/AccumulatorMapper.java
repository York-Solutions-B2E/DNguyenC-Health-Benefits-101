package com.healthbenefits101.healthbenefitsbackend.mapper;

import com.healthbenefits101.healthbenefitsbackend.dto.AccumulatorDto;
import com.healthbenefits101.healthbenefitsbackend.entity.Accumulator;

public class AccumulatorMapper {

    public static AccumulatorDto mapToAccumulatorDto(Accumulator accumulator) {
        return new AccumulatorDto(
                accumulator.getId(),
                accumulator.getEnrollmentId(),
                accumulator.getType(),
                accumulator.getTier(),
                accumulator.getLimitAmount(),
                accumulator.getUsedAmount()
        );
    }

    public static Accumulator mapToAccumulator(AccumulatorDto accumulatorDto) {
        return new Accumulator(
                accumulatorDto.getId(),
                accumulatorDto.getEnrollmentId(),
                accumulatorDto.getType(),
                accumulatorDto.getTier(),
                accumulatorDto.getLimitAmount(),
                accumulatorDto.getUsedAmount()
        );
    }
}
