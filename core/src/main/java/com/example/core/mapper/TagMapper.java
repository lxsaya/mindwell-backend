package com.example.core.mapper;

import com.example.core.dto.TagDto;
import com.example.core.entity.TagEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TagMapper {
    TagDto toDto(TagEntity tagEntity);
}