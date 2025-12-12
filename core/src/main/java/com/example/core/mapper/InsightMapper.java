package com.example.core.mapper;

import com.example.core.dto.InsightDto;
import com.example.core.entity.InsightEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {JournalEntryMapper.class})
public interface InsightMapper {

    @Mapping(source = "exampleEntries", target = "exampleEntries")
    @Mapping(source = "pattern.type", target = "type")
    InsightDto toDto(InsightEntity insightEntity);
}