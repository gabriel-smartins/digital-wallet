package com.github.gabrielsmartins.wallet.domain.valueObject;

import java.util.UUID;

public record WalletId(UUID id) {

    public WalletId() {
        this(UUID.randomUUID());
    }
}
