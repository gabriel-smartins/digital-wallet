package com.github.gabrielsmartins.wallet.application.output;

import com.github.gabrielsmartins.wallet.domain.model.User;

public record UserOutput(String id, String name, String email) {
    public static UserOutput from(User user) {
        return new UserOutput(
                user.getId().id().toString(),
                user.getName(),
                user.getEmail()
        );
    }
}
