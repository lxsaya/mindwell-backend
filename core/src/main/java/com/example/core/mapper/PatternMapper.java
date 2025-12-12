package com.example.core.mapper;

import com.example.core.dto.PatternDto;
import com.example.core.dto.request.PatternRequest;
import com.example.core.entity.PatternEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface PatternMapper {

    // Entity -> DTO
    PatternDto toDto(PatternEntity entity);

    // DTO -> Entity (для создания)
    PatternEntity toEntity(PatternRequest request);

    // DTO -> Entity (для обновления существующей)
    void updateFromDto(PatternRequest request, @MappingTarget PatternEntity entity);
}