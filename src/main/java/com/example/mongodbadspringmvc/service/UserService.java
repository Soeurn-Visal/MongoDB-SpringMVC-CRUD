package com.example.mongodbadspringmvc.service;

import com.example.mongodbadspringmvc.dto.FilterDto;
import com.example.mongodbadspringmvc.dto.UserRequest;
import com.example.mongodbadspringmvc.dto.UserResponse;
import org.springframework.data.domain.Page;

public interface UserService {

    Page<UserResponse> filterUsers(FilterDto filter, int page, int size);

    Page<UserResponse> findAll(int page, int size);

    UserResponse findById(String id);

    UserResponse create(UserRequest userRequest);

    void deleteById(String id);

}
