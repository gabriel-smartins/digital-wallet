package com.github.gabrielsmartins.wallet.infrastructure.persistence.mapper;

import com.github.gabrielsmartins.wallet.domain.model.Wallet;
import com.github.gabrielsmartins.wallet.domain.valueObject.UserId;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.entity.UserEntity;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.entity.WalletEntity;

public class WalletMapper {

    public static WalletEntity toEntity(Wallet domain) {

        if (domain == null) return null;

        return WalletEntity.builder()
                .id(domain.getId().id())
                .user(UserEntity.builder().id(domain.getUserId().id()).build())
                .balance(domain.getBalance())
                .version(domain.getVersion())
                .createdAt(domain.getCreatedAt())
                .build();
    }

    public static Wallet toDomain(WalletEntity entity) {

        if (entity == null) return null;

        return new Wallet(
                new WalletId(entity.getId()),
                new UserId(entity.getUser().getId()),
                entity.getBalance(),
                entity.getVersion(),
                entity.getCreatedAt()
        );
    }
}
