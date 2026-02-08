package com.devsenior.svacca.user.model.dto;

import java.util.List;

import org.hibernate.validator.constraints.Length;

import com.devsenior.svacca.user.model.shared.Role;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public class UserRequest {

    @NotBlank(message = "El nombre de usuario es requerido")
    private String userName;

    @NotBlank(message = "La contraseña es requerida")
    @Length(min = 6, message = "La contraseña debe tener mínimo 6 carácteres")
    private String password;

    @NotBlank(message = "El correo electrónico es requerido")
    @Email(message = "El correo electrónico no tiene un formato válido")
    private String email;

    @NotEmpty(message = "La lista de roles no puede estar vacía")
    private List<Role> roles;
    
    private String avatar;

    @JsonProperty("color_theme")
    private String colorTheme;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public String getColorTheme() {
        return colorTheme;
    }

    public void setColorTheme(String colorTheme) {
        this.colorTheme = colorTheme;
    }

}
