package com.github.gabrielsmartins.wallet.domain.repository;

import com.github.gabrielsmartins.wallet.domain.model.WalletTransaction;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface WalletTransactionRepository {

    WalletTransaction save(WalletTransaction walletTransaction);

    Page<WalletTransaction> findAllByWalletId(WalletId walletId, Pageable pageable);
}
