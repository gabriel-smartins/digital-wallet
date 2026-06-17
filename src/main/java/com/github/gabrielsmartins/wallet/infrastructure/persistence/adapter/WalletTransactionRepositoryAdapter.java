package com.github.gabrielsmartins.wallet.infrastructure.persistence.adapter;

import com.github.gabrielsmartins.wallet.domain.model.WalletTransaction;
import com.github.gabrielsmartins.wallet.domain.repository.WalletTransactionRepository;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.mapper.WalletTransactionMapper;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.repository.WalletTransactionJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public class WalletTransactionRepositoryAdapter implements WalletTransactionRepository {

    private final WalletTransactionJpaRepository walletTransactionJpaRepository;

    public WalletTransactionRepositoryAdapter(WalletTransactionJpaRepository walletTransactionJpaRepository) {
        this.walletTransactionJpaRepository = walletTransactionJpaRepository;
    }

    @Override
    public WalletTransaction save(WalletTransaction walletTransaction) {

        var entity = WalletTransactionMapper.toEntity(walletTransaction);
        var savedEntity = walletTransactionJpaRepository.save(entity);

        return WalletTransactionMapper.toDomain(savedEntity);
    }

    @Override
    public Page<WalletTransaction> findAllByWalletId(WalletId walletId, Pageable pageable) {
        return walletTransactionJpaRepository.findAllByWalletId(walletId.id(), pageable)
                .map(WalletTransactionMapper::toDomain);
    }
}
