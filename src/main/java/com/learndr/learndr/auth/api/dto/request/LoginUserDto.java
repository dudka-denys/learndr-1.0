package com.learndr.learndr.auth.api.dto.request;

import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.NotBlank;

public record LoginUserDto(
    @NotBlank(message = "Email must not be empty") @Length(max = 255) String email,
    @NotBlank(message = "Email must not be empty") @Length(max = 255) String password) {
}
