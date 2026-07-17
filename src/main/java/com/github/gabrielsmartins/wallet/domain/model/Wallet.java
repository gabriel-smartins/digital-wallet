package com.github.gabrielsmartins.wallet.domain.model;

import com.github.gabrielsmartins.wallet.domain.exception.InsufficientBalanceException;
import com.github.gabrielsmartins.wallet.domain.exception.InvalidAmountException;
import com.github.gabrielsmartins.wallet.domain.valueObject.UserId;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import lombok.Getter;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@Getter
public class Wallet {

    private final WalletId id;
    private final UserId userId;
    private BigDecimal balance;
    private final Long version;
    private final LocalDateTime createdAt;

    public Wallet(UserId userId) {
        this.id = new WalletId();
        this.userId = userId;
        this.balance = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
        this.version = null;
        this.createdAt = LocalDateTime.now();
    }

    public Wallet(WalletId id, UserId userId, BigDecimal balance, Long version, LocalDateTime createdAt) {
        this.id = id;
        this.userId = userId;
        this.balance = balance;
        this.version = version;
        this.createdAt = createdAt;
    }

    public void deposit(BigDecimal amount) {

        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("O valor do depósito deve ser maior do que zero.");
        }

        this.balance = this.balance.add(amount).setScale(2, RoundingMode.HALF_EVEN);
    }

    public void withdraw(BigDecimal amount) {

        if(amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("O valor do saque deve ser maior do que zero.");
        }

        if(this.balance.compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Saldo insuficiente para esta operação");
        }

        this.balance = this.balance.subtract(amount).setScale(2, RoundingMode.HALF_EVEN);
    }
}
