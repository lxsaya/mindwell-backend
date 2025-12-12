package com.example.core.mapper;

import com.example.core.dto.JournalEntryDto;
import com.example.core.entity.JournalEntryEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {TagMapper.class})
public interface JournalEntryMapper {
    @Mapping(source = "tags", target = "tags")
    JournalEntryDto toDto(JournalEntryEntity journalEntryEntity);
}
