package com.example.mongodbspringmvccrud.service.serviceImpl;


import com.example.mongodbspringmvccrud.domain.User;
import com.example.mongodbspringmvccrud.dto.UserRequest;
import com.example.mongodbspringmvccrud.dto.UserResponse;
import com.example.mongodbspringmvccrud.mapper.UserMapper;
import com.example.mongodbspringmvccrud.repository.UserRepository;
import com.example.mongodbspringmvccrud.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;


    @Override
    public UserResponse create(UserRequest userRequest) {
        // Map data from DTO
        User user =  userMapper.toUser(userRequest);
        User savedUser = userRepository.save(user).block();
        return userMapper.fromUser(savedUser);
    }

    @Override
    public UserResponse getById(String id) {
        User user = userRepository.findById(id)
                .blockOptional()
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return userMapper.fromUser(user);
    }

    @Override
    public List<UserResponse> findAllUsers() {
        return  userRepository.findAll().toStream()
                .map(userMapper::fromUser)
                .toList();
    }

    @Override
    public UserResponse updateById(String id, UserRequest userRequest) {
        User existing = userRepository.findById(id)
                .blockOptional()
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        User mapped = userMapper.toUser(userRequest);
        mapped.setId(existing.getId());
        User saved = userRepository.save(mapped).block();
        return userMapper.fromUser(saved);
    }


    @Override
    public void deleteById(String id) {
        userRepository.findById(id)
                .blockOptional()
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));

        userRepository.deleteById(id).block();
    }




}
