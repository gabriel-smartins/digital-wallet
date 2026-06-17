package com.github.gabrielsmartins.wallet.application.output;

import com.github.gabrielsmartins.wallet.domain.model.Wallet;

import java.math.BigDecimal;

public record BalanceOutput(BigDecimal balance) {
    public static BalanceOutput from(Wallet wallet) {
        return new BalanceOutput(wallet.getBalance());
    }
}
