package com.github.gabrielsmartins.wallet.infrastructure.persistence.adapter;

import com.github.gabrielsmartins.wallet.domain.model.Wallet;
import com.github.gabrielsmartins.wallet.domain.repository.WalletRepository;
import com.github.gabrielsmartins.wallet.domain.valueObject.UserId;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.entity.UserEntity;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.mapper.WalletMapper;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.repository.UserJpaRepository;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.repository.WalletJpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class WalletRepositoryAdapter implements WalletRepository {

    private final WalletJpaRepository walletJpaRepository;
    private final UserJpaRepository userJpaRepository;

    public WalletRepositoryAdapter(WalletJpaRepository walletJpaRepository, UserJpaRepository userJpaRepository) {
        this.walletJpaRepository = walletJpaRepository;
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public Wallet save(Wallet wallet) {

        var entity = WalletMapper.toEntity(wallet);

        UserEntity userProxy = userJpaRepository.getReferenceById(wallet.getUserId().id());
        var entityToSave = entity.toBuilder().user(userProxy).build();

        var savedEntity = walletJpaRepository.save(entityToSave);

        return WalletMapper.toDomain(savedEntity);
    }

    @Override
    public Optional<Wallet> findById(WalletId id) {
        return walletJpaRepository.findById(id.id())
                .map(WalletMapper::toDomain);
    }

    @Override
    public Optional<Wallet> findByUserId(UserId userId) {
        return walletJpaRepository.findByUser_Id(userId.id())
                .map(WalletMapper::toDomain);
    }

    @Override
    public Optional<Wallet> findByIdWithLock(WalletId id) {
        return walletJpaRepository.findByIdWithLock(id.id())
                .map(WalletMapper::toDomain);
    }
}
