package com.example.mapping;

import com.example.dto.UserDto;
import com.example.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;


@Mapper
public interface UserMap {

    UserMap INSTANCE = Mappers.getMapper(UserMap.class);
    User toModel(UserDto userDto);
    UserDto toDTO(User user);

}
