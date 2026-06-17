package com.github.gabrielsmartins.wallet.infrastructure.persistence.mapper;

import com.github.gabrielsmartins.wallet.domain.model.WalletTransaction;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletTransactionsId;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.entity.WalletEntity;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.entity.WalletTransactionEntity;

import java.util.UUID;

public class WalletTransactionMapper {

    public static WalletTransactionEntity toEntity(WalletTransaction domain) {

        if (domain == null) return null;

        WalletEntity walletProxy = WalletEntity.builder()
                .id(domain.getWalletId().id())
                .build();

        WalletEntity relatedWalletProxy = null;
        if (domain.getRelatedWalletId() != null) {
            relatedWalletProxy = WalletEntity.builder()
                    .id(domain.getRelatedWalletId().id())
                    .build();
        }

        return WalletTransactionEntity.builder()
                .id(domain.getId().id())
                .wallet(walletProxy)
                .relatedWallet(relatedWalletProxy)
                .type(domain.getType())
                .amount(domain.getAmount())
                .balanceAfter(domain.getBalanceAfter())
                .createdAt(domain.getCreatedAt())
                .build();
    }

    public static WalletTransaction toDomain(WalletTransactionEntity entity) {

        if (entity == null) return null;

        UUID relatedId = null;
        if(entity.getRelatedWallet() != null) {
            relatedId = entity.getRelatedWallet().getId();
        }

        return new WalletTransaction(
                new WalletTransactionsId(entity.getId()),
                new WalletId(entity.getWallet().getId()),
                new WalletId(relatedId),
                entity.getType(),
                entity.getAmount(),
                entity.getBalanceAfter(),
                entity.getCreatedAt()
        );
    }
}
