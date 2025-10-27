package com.healthbenefits101.healthbenefitsbackend.service.impl;

import com.healthbenefits101.healthbenefitsbackend.dto.AccumulatorDto;
import com.healthbenefits101.healthbenefitsbackend.entity.Accumulator;
import com.healthbenefits101.healthbenefitsbackend.exception.ResourceNotFoundException;
import com.healthbenefits101.healthbenefitsbackend.mapper.AccumulatorMapper;
import com.healthbenefits101.healthbenefitsbackend.repository.AccumulatorRepository;
import com.healthbenefits101.healthbenefitsbackend.service.AccumulatorService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AccumulatorServiceImpl implements AccumulatorService {

    private AccumulatorRepository accumulatorRepository;

    @Override
    public AccumulatorDto createAccumulator(AccumulatorDto accumulatorDto) {

        Accumulator accumulator = AccumulatorMapper.mapToAccumulator(accumulatorDto);
        Accumulator savedAccumulator = accumulatorRepository.save(accumulator);
        return AccumulatorMapper.mapToAccumulatorDto(savedAccumulator);
    }

    @Override
    public AccumulatorDto getAccumulatorById(UUID accumulatorId) {
        Accumulator accumulator = accumulatorRepository.findById(accumulatorId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Accumulator does not exist with given id:" +  accumulatorId));
        return AccumulatorMapper.mapToAccumulatorDto(accumulator);
    }

    @Override
    public List<AccumulatorDto> getAllAccumulators() {
        List<Accumulator> accumulators = accumulatorRepository.findAll();
        return accumulators.stream()
                .map(AccumulatorMapper::mapToAccumulatorDto)
                .collect(Collectors.toList());
    }

    @Override
    public AccumulatorDto updateAccumulator(UUID accumulatorId, AccumulatorDto updatedAccumulator) {

        Accumulator accumulator = accumulatorRepository.findById(accumulatorId).orElseThrow(
                () -> new  ResourceNotFoundException("Accumulator does not exist with given id:" + accumulatorId)
        );

        accumulator.setId(updatedAccumulator.getId());
        accumulator.setEnrollmentId(updatedAccumulator.getEnrollmentId());
        accumulator.setType(updatedAccumulator.getType());
        accumulator.setTier(updatedAccumulator.getTier());
        accumulator.setLimitAmount(updatedAccumulator.getLimitAmount());
        accumulator.setUsedAmount(updatedAccumulator.getUsedAmount());

        Accumulator updatedAccumulatorObj = accumulatorRepository.save(accumulator);
        return AccumulatorMapper.mapToAccumulatorDto(updatedAccumulatorObj);
    }

    @Override
    public void deleteAccumulator(UUID accumulatorId) {

        Accumulator accumulator = accumulatorRepository.findById(accumulatorId).orElseThrow(
                () -> new ResourceNotFoundException("Accumulator does not exist with given id:" + accumulatorId)
        );
        accumulatorRepository.deleteById(accumulatorId);

    }
}
