package com.github.gabrielsmartins.wallet.domain.valueObject;

import java.util.UUID;

public record UserId(UUID id) {

    public UserId () {
        this(UUID.randomUUID());
    }
}
