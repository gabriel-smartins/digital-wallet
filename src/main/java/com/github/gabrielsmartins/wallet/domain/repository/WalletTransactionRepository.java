package com.github.gabrielsmartins.wallet.domain.repository;

import com.github.gabrielsmartins.wallet.domain.model.WalletTransaction;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;

import java.util.List;

public interface WalletTransactionRepository {

    WalletTransaction save(WalletTransaction walletTransaction);

    List<WalletTransaction> findAllByWalletId(WalletId walletId);
}
