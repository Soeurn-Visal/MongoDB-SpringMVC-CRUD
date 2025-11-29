package com.example.mongodbspringmvccrud.mapper;


import com.example.mongodbspringmvccrud.domain.User;
import com.example.mongodbspringmvccrud.dto.UserRequest;
import com.example.mongodbspringmvccrud.dto.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // DTO → Domain (Entity)
    @Mapping(target="id", ignore = true) // ignore ID when creating user


    User toUser(UserRequest userRequest);
    // Domain → DTO
    UserResponse fromUser(User user);


}
