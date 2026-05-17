package com.example.labs.dto;

import com.example.labs.model.AppUser;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank
    private String username;
    @NotBlank
    private String password;
    private AppUser.Role role = AppUser.Role.USER;
}
