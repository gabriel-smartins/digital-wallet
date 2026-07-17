package com.github.gabrielsmartins.wallet.infrastructure.http.dto.response;

import com.github.gabrielsmartins.wallet.application.output.WalletTransactionsOutput;
import com.github.gabrielsmartins.wallet.domain.enums.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record WalletTransactionsResponse(UUID id,
                                         UUID walletId,
                                         UUID relatedWalletId,
                                         TransactionType type,
                                         BigDecimal amount,
                                         BigDecimal balanceAfter,
                                         LocalDateTime createdAt) {

    public static WalletTransactionsResponse from(WalletTransactionsOutput output) {
        return new WalletTransactionsResponse(
                output.id(),
                output.walletId(),
                output.relatedWalletId() != null ? output.relatedWalletId() : null,
                output.type(),
                output.amount(),
                output.balanceAfter(),
                output.createdAt()
        );
    }
}
