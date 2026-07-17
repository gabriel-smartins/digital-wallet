package com.github.gabrielsmartins.wallet.infrastructure.http.dto.response;

import com.github.gabrielsmartins.wallet.application.output.UserOutput;

import java.util.UUID;

public record UserResponse(
        UUID userId,
        String name,
        String email
) {
    public static UserResponse toUserResponse(UserOutput output) {
        return new UserResponse(UUID.fromString(output.id()), output.name(), output.email());
    }
}
