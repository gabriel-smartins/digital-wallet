package com.github.gabrielsmartins.wallet.infrastructure.persistence.repository;

import com.github.gabrielsmartins.wallet.infrastructure.persistence.entity.NotificationLogEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface NotificationLogJpaRepository extends JpaRepository<NotificationLogEntity, UUID> {

    int countByTransferIdAndRecipientEmail(UUID transferId, String recipientEmail);
}
