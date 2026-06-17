package com.github.gabrielsmartins.wallet.infrastructure.persistence.mapper;

import com.github.gabrielsmartins.wallet.domain.model.User;
import com.github.gabrielsmartins.wallet.domain.model.Wallet;
import com.github.gabrielsmartins.wallet.domain.valueObject.UserId;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.entity.UserEntity;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.entity.WalletEntity;

public class UserMapper {

    public static UserEntity toEntity(User domain) {

        if (domain == null) return null;

        return UserEntity.builder()
                .id(domain.getId().id())
                .name(domain.getName())
                .email(domain.getEmail())
                .password(domain.getPassword())
                .createdAt(domain.getCreatedAt())
                .build();
    }

    public static User toDomain(UserEntity entity) {

        if (entity == null) return null;

        return new User(
                new UserId(entity.getId()),
                entity.getName(),
                entity.getEmail(),
                entity.getPassword(),
                entity.getCreatedAt()
        );
    }
}
