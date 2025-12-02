package com.example.mongodbadspringmvc.dto;

public record UserResponse(
        String id,
        String name,
        String email,
        Integer age,
        String username,
        String phone
) {
}
