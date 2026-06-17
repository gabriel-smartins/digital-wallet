package com.github.gabrielsmartins.wallet.application.output;

import com.github.gabrielsmartins.wallet.domain.enums.TransactionType;
import com.github.gabrielsmartins.wallet.domain.model.WalletTransaction;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record WalletTransactionsOutput (UUID id,
                                        UUID walletId,
                                        UUID relatedWalletId,
                                        TransactionType type,
                                        BigDecimal amount,
                                        BigDecimal balanceAfter,
                                        LocalDateTime createdAt
                                        ) {
    public static WalletTransactionsOutput from(WalletTransaction walletTransaction) {
        return new WalletTransactionsOutput(
                walletTransaction.getId().id(),
                walletTransaction.getWalletId().id(),
                walletTransaction.getRelatedWalletId().id(),
                walletTransaction.getType(),
                walletTransaction.getAmount(),
                walletTransaction.getBalanceAfter(),
                walletTransaction.getCreatedAt()
                );
    }
}
