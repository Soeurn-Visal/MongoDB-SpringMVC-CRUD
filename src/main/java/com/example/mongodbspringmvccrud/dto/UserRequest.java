package com.example.mongodbspringmvccrud.dto;

public record UserRequest(
        String name,
        String email,
        String username,
        String phone
) {
}
