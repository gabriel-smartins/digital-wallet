package com.github.gabrielsmartins.wallet.domain.valueObject;

import java.util.UUID;

public record WalletTransactionsId(UUID id) {

    public WalletTransactionsId() {
        this(UUID.randomUUID());
    }
}
