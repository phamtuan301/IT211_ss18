package com.example.ex1ss18.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank
    private String phone;

    @NotBlank
    private String password;

    @Email
    private String email;
}


