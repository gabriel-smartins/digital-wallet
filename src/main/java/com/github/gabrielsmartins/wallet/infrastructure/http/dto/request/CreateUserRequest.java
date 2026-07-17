package com.github.gabrielsmartins.wallet.infrastructure.http.dto.request;

import com.github.gabrielsmartins.wallet.application.input.CreateUserInput;
import jakarta.validation.constraints.NotBlank;

public record CreateUserRequest(

        @NotBlank
        String name,

        @NotBlank
        String email,

        @NotBlank
        String password

) {

    public static CreateUserInput toInput(CreateUserRequest request,  String encodedPassword) {
        return new CreateUserInput(request.name, request.email, encodedPassword);
    }
}
