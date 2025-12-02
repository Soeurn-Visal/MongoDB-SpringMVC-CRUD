package com.example.mongodbadspringmvc.mapper;


import com.example.mongodbadspringmvc.domain.User;
import com.example.mongodbadspringmvc.dto.UserRequest;
import com.example.mongodbadspringmvc.dto.UserResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {


    User fromUser(UserRequest userRequest);

    UserResponse toUserResponse(User user);

}