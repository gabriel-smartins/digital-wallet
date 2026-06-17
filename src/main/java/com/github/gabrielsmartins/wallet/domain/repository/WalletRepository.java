package com.github.gabrielsmartins.wallet.domain.repository;

import com.github.gabrielsmartins.wallet.domain.model.Wallet;
import com.github.gabrielsmartins.wallet.domain.valueObject.UserId;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;

import java.util.Optional;

public interface WalletRepository {

    Wallet save(Wallet wallet);

    Optional<Wallet> findById(WalletId id);

    Optional<Wallet> findByUserId(UserId userId);

    Optional<Wallet> findByIdWithLock(WalletId id);
}
