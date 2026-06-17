package com.github.gabrielsmartins.wallet.infrastructure.persistence.repository;

import com.github.gabrielsmartins.wallet.infrastructure.persistence.entity.WalletTransactionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface WalletTransactionJpaRepository extends JpaRepository<WalletTransactionEntity, UUID> {

    Page<WalletTransactionEntity> findAllByWalletId(UUID walletId, Pageable pageable);
}
