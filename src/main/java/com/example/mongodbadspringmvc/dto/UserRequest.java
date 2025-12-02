package com.example.mongodbadspringmvc.dto;

public record UserRequest(
        String name,
        String email,
        Integer age,
        String username,
        String phone

) {
}
