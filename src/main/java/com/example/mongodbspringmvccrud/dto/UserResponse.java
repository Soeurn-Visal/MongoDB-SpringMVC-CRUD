package com.example.mongodbspringmvccrud.dto;

public record UserResponse(
        String id,
        String name,
        String username,
        String email,
        String phone
) {
}
