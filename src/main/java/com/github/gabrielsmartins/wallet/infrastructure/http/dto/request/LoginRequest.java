package com.github.gabrielsmartins.wallet.infrastructure.http.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(

        @NotBlank(message = "E-mail cannot be empty.")
        @Email(message = "Invalid e-mail format.")
        String email,

        @NotBlank(message = "Password cannot be empty.")
        String password) {
}
