package com.github.gabrielsmartins.wallet.infrastructure.persistence.adapter;

import com.github.gabrielsmartins.wallet.domain.model.WalletTransaction;
import com.github.gabrielsmartins.wallet.domain.repository.WalletTransactionRepository;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.entity.WalletEntity;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.mapper.WalletTransactionMapper;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.repository.WalletJpaRepository;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.repository.WalletTransactionJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

@Repository
public class WalletTransactionRepositoryAdapter implements WalletTransactionRepository {

    private final WalletTransactionJpaRepository walletTransactionJpaRepository;
    private final WalletJpaRepository walletJpaRepository;

    public WalletTransactionRepositoryAdapter(WalletTransactionJpaRepository walletTransactionJpaRepository, WalletJpaRepository walletJpaRepository) {
        this.walletTransactionJpaRepository = walletTransactionJpaRepository;
        this.walletJpaRepository = walletJpaRepository;
    }

    @Override
    public WalletTransaction save(WalletTransaction walletTransaction) {

        var entity = WalletTransactionMapper.toEntity(walletTransaction);

        var walletProxy = walletJpaRepository.getReferenceById(walletTransaction.getWalletId().id());

        WalletEntity relatedWalletProxy = null;

        if (walletTransaction.getRelatedWalletId() != null) {
            relatedWalletProxy = walletJpaRepository.getReferenceById(walletTransaction.getRelatedWalletId().id());
        }

        var entityToSave = entity.toBuilder()
                .wallet(walletProxy)
                .relatedWallet(relatedWalletProxy)
                .build();

        var savedEntity = walletTransactionJpaRepository.save(entityToSave);

        return WalletTransactionMapper.toDomain(savedEntity);
    }

    @Override
    public Page<WalletTransaction> findAllByWalletId(WalletId walletId, Pageable pageable) {
        return walletTransactionJpaRepository.findAllByWalletId(walletId.id(), pageable)
                .map(WalletTransactionMapper::toDomain);
    }
}
