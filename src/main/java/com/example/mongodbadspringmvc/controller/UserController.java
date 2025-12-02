package com.example.mongodbadspringmvc.controller;


import com.example.mongodbadspringmvc.dto.FilterDto;
import com.example.mongodbadspringmvc.dto.UserRequest;
import com.example.mongodbadspringmvc.dto.UserResponse;
import com.example.mongodbadspringmvc.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteUserById(@PathVariable String id) {
        userService.deleteById(id);
    }

    @PostMapping("/filter")
    public Page<UserResponse> filterUsers(@RequestBody FilterDto filter,
                                          @RequestParam(defaultValue = "0") int page,
                                          @RequestParam(defaultValue = "25") int size) {


        return userService.filterUsers(filter,page,size);

    }

    @GetMapping
    public Page<UserResponse> findAll(
            @RequestParam(required = false, defaultValue = "0") int page,
            @RequestParam(required = false, defaultValue = "25") int size
    ) {
        return userService.findAll(page, size);
    }

    @GetMapping("/{id}")
    public UserResponse findById(@PathVariable String id) {
        return userService.findById(id);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public UserResponse create(@RequestBody UserRequest userRequest) {
         return userService.create(userRequest);
    }
}