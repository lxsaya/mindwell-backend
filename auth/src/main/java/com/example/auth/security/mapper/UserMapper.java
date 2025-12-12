package com.example.auth.security.mapper;

import com.example.auth.security.dto.UserDto;
import com.example.auth.security.entity.UserEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toDto(UserEntity userEntity);
}