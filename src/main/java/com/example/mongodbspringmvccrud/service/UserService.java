package com.example.mongodbspringmvccrud.service;


import com.example.mongodbspringmvccrud.dto.UserRequest;
import com.example.mongodbspringmvccrud.dto.UserResponse;


import java.util.List;

public interface UserService {
    UserResponse create(UserRequest userRequest);
    UserResponse getById(String id);
    List<UserResponse> findAllUsers();
    UserResponse updateById(String id, UserRequest userRequest);
    void deleteById(String id);

}
