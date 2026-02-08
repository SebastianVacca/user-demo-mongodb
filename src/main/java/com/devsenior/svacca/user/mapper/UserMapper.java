package com.devsenior.svacca.user.mapper;

import org.springframework.stereotype.Component;

import com.devsenior.svacca.user.model.document.User;
import com.devsenior.svacca.user.model.dto.UserRequest;
import com.devsenior.svacca.user.model.dto.UserResponse;
import com.devsenior.svacca.user.model.shared.Configuration;

@Component
public class UserMapper {
    public User toDocument(UserRequest info) {
        var response = new User();
        response.setUserName(info.getUserName());
        response.setPassword(info.getPassword());
        response.setEmail(info.getEmail());
        response.setRoles(info.getRoles());

        var configuration = new Configuration();
        configuration.setAvatar(info.getAvatar());
        configuration.setColorTheme(info.getColorTheme());
        configuration.setActive(true);

        response.setConfiguration(configuration);

        return response;
    }

    public UserResponse toResponse(User document) {
        var response = new UserResponse();
        response.setId(document.getId());
        response.setUserName(document.getUserName());
        response.setEmail(document.getEmail());
        response.setRoles(document.getRoles());
        response.setAvatar(document.getConfiguration().getAvatar());
        response.setColorTheme(document.getConfiguration().getColorTheme());
        response.setActive(document.getConfiguration().getActive());

        return response;
    }
}
