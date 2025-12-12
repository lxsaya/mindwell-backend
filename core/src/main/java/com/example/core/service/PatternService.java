package com.example.core.service;

import com.example.core.dto.PatternDto;
import com.example.core.dto.request.PatternRequest;
import com.example.core.entity.PatternEntity;
import com.example.core.exception.PatternNotFoundException;
import com.example.core.mapper.PatternMapper;
import com.example.core.repository.PatternRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PatternService {

    private final PatternRepository patternRepository;
    private final PatternMapper patternMapper;

    @Transactional(readOnly = true)
    public List<PatternDto> findAll() {
        return patternRepository.findAll().stream()
                .map(patternMapper::toDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public PatternDto findById(UUID patternId) {
        return patternRepository.findById(patternId)
                .map(patternMapper::toDto)
                .orElseThrow(() -> new PatternNotFoundException(patternId));
    }

    @Transactional
    public PatternDto create(PatternRequest request) {
        PatternEntity entity = patternMapper.toEntity(request);
        PatternEntity savedEntity = patternRepository.save(entity);
        return patternMapper.toDto(savedEntity);
    }

    @Transactional
    public PatternDto update(UUID patternId, PatternRequest request) {
        PatternEntity entity = patternRepository.findById(patternId)
                .orElseThrow(() -> new PatternNotFoundException(patternId));

        patternMapper.updateFromDto(request, entity);
        PatternEntity updatedEntity = patternRepository.save(entity);
        return patternMapper.toDto(updatedEntity);
    }

    @Transactional
    public void delete(UUID patternId) {
        if (!patternRepository.existsById(patternId)) {
            throw new PatternNotFoundException(patternId);
        }
        patternRepository.deleteById(patternId);
    }
}