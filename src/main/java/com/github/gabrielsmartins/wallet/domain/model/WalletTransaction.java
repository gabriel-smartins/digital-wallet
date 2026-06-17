package com.github.gabrielsmartins.wallet.domain.model;

import com.github.gabrielsmartins.wallet.domain.enums.TransactionType;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletTransactionsId;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
public class WalletTransaction {

    private WalletTransactionsId id;
    private WalletId walletId;
    private WalletId relatedWalletId;


    private TransactionType type;
    private BigDecimal amount;
    private BigDecimal balanceAfter;

    private LocalDateTime createdAt;

    public WalletTransaction() {
    }

    public WalletTransaction(WalletTransactionsId id, WalletId walletId,
                             WalletId relatedWalletId, TransactionType type,
                             BigDecimal amount, BigDecimal balanceAfter, LocalDateTime createdAt) {
        this.id = id;
        this.relatedWalletId = relatedWalletId;
        this.walletId = walletId;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.createdAt = createdAt;
    }

    public WalletTransaction(WalletId walletId,
                             TransactionType type, BigDecimal amount,
                             BigDecimal balanceAfter) {
        this.id = new WalletTransactionsId();
        this.walletId = walletId;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.createdAt = LocalDateTime.now();
    }

    public WalletTransaction(WalletId walletId, WalletId relatedWalletId,
                             TransactionType type, BigDecimal amount, BigDecimal balanceAfter) {
        this.id = new WalletTransactionsId();
        this.walletId = walletId;
        this.relatedWalletId = relatedWalletId;
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
        this.createdAt = LocalDateTime.now();
    }
}
