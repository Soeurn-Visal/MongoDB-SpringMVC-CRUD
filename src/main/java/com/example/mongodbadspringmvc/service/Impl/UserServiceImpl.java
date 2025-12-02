package com.example.mongodbadspringmvc.service.Impl;




import com.example.mongodbadspringmvc.domain.User;
import com.example.mongodbadspringmvc.dto.FilterDto;
import com.example.mongodbadspringmvc.dto.UserRequest;
import com.example.mongodbadspringmvc.dto.UserResponse;
import com.example.mongodbadspringmvc.filter.FilteringFactory;
import com.example.mongodbadspringmvc.mapper.UserMapper;
import com.example.mongodbadspringmvc.repository.UserRepository;
import com.example.mongodbadspringmvc.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;


@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;


    @Override
    public Page<UserResponse> filterUsers(FilterDto filter, int page, int size) {
        Sort sortByName = Sort.by(Sort.Direction.ASC, "name");
        Pageable pageable = PageRequest.of(page, size, sortByName);

        Page<User> filteredUsers = userRepository.findAllWithFilter(User.class,
                                    FilteringFactory.parseFromParams(filter.filter(),
                                    User.class ), pageable);


        return  filteredUsers.map(userMapper::toUserResponse);
    }

    @Override
    public Page<UserResponse> findAll(int page, int size) {

        Sort sortByName = Sort.by(Sort.Direction.ASC, "name");
        Pageable pageable = PageRequest.of(page, size, sortByName);

        Page<User> users = userRepository
                .findAll(pageable);

        return users.map(userMapper::toUserResponse);
    }

    @Override
    public UserResponse findById(String id) {
        return userRepository
                .findById(id)
                .map(userMapper::toUserResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User with id " + id + " not found"
                ));
    }

    @Override
    public UserResponse create(UserRequest userRequest) {
        User user = userMapper.fromUser(userRequest);
        return userMapper.toUserResponse(userRepository.save(user));
    }

    @Override
    public void deleteById(String id) {
        userRepository.deleteById(id);
    }
}
