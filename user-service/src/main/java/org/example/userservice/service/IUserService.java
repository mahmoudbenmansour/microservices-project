package org.example.userservice.service;


import org.example.userservice.dto.UserDto;
import org.example.userservice.dto.UserResponse;
import org.example.userservice.entity.User;

import java.util.List;

public interface IUserService {

    User createUser(User user);

    User updateUser(Long id, User user);

    void deleteUser(Long id);

    UserResponse getUserById(Long id);

    List<UserResponse> getAllUsers();

    User getUserByEmail(String email);

    User getUserByEmailAndPassword(String email, String password);
}