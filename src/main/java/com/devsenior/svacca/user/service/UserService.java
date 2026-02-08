package com.devsenior.svacca.user.service;

import java.util.List;

import com.devsenior.svacca.user.model.dto.UserRequest;
import com.devsenior.svacca.user.model.dto.UserResponse;

public interface UserService {
    UserResponse save(UserRequest user);

    List<UserResponse> getAll();

    UserResponse getById(String id);

    void delete(String id);

    UserResponse getByUserName(String userName);

}
