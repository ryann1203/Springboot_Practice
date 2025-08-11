package com.group.libraryapp.service.user;

import com.group.libraryapp.dto.user.request.UserCreateRequest;
import com.group.libraryapp.dto.user.request.UserUpdateRequest;
import com.group.libraryapp.dto.user.response.UserResponse;
import com.group.libraryapp.repository.user.UserJdbcRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceV1 {

    private final UserJdbcRepository UserJdbcRepository;

    public UserServiceV1(UserJdbcRepository UserJdbcRepository) {
        this.UserJdbcRepository = UserJdbcRepository;
    }

    public void saveUser(UserCreateRequest request) {
        UserJdbcRepository.saveUser(request.getName(), request.getAge());
    }

    public void updateUser(UserUpdateRequest request) {
        boolean isUserNotExist = UserJdbcRepository.isUserNotExist(request.getId());
        if (isUserNotExist) {
            throw new IllegalArgumentException();
        }

        UserJdbcRepository.updateUser(request.getName(), request.getId());
    }

    public List<UserResponse> getUsers() {
        return UserJdbcRepository.getUsers();
    }

    public void deleteUser(String name){
        if (UserJdbcRepository.isUserNotExist(name)) {
            throw new IllegalArgumentException();
        }
        UserJdbcRepository.deleteUser(name);
    }

}
