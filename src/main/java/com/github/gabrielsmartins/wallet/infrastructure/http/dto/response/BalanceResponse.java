package com.github.gabrielsmartins.wallet.infrastructure.http.dto.response;

import com.github.gabrielsmartins.wallet.application.output.BalanceOutput;

import java.math.BigDecimal;

public record BalanceResponse(BigDecimal balance) {

    public static BalanceResponse toBalanceResponse(BalanceOutput balanceOutput) {
        return new BalanceResponse(balanceOutput.balance());
    }
}
