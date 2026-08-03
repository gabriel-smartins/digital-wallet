package com.github.gabrielsmartins.wallet.infrastructure.messaging;

import com.github.gabrielsmartins.wallet.infrastructure.persistence.entity.NotificationLogEntity;
import com.github.gabrielsmartins.wallet.infrastructure.persistence.repository.NotificationLogJpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class NotificationLogService {

    private final NotificationLogJpaRepository repository;

    public NotificationLogService(NotificationLogJpaRepository repository) {
        this.repository = repository;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void registerAttempt(UUID transferId, String recipientEmail, String status,
                                String error) {

        int attemptNumber = repository.countByTransferIdAndRecipientEmail(transferId, recipientEmail) + 1;

        NotificationLogEntity log = NotificationLogEntity.builder()
                .transferId(transferId)
                .recipientEmail(recipientEmail)
                .status(status)
                .errorMessage(error)
                .attempt(attemptNumber)
                .build();

        repository.save(log);
    }
}
