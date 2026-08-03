package com.github.gabrielsmartins.wallet.application.useCase;

import com.github.gabrielsmartins.wallet.domain.enums.TransactionType;
import com.github.gabrielsmartins.wallet.domain.exception.ResourceNotFoundException;
import com.github.gabrielsmartins.wallet.domain.exception.SelfTransferException;
import com.github.gabrielsmartins.wallet.domain.model.Wallet;
import com.github.gabrielsmartins.wallet.domain.model.WalletTransaction;
import com.github.gabrielsmartins.wallet.domain.repository.WalletRepository;
import com.github.gabrielsmartins.wallet.domain.repository.WalletTransactionRepository;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import com.github.gabrielsmartins.wallet.infrastructure.messaging.TransferCompletedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class TransferUseCase {

    private final WalletRepository walletRepository;
    private final WalletTransactionRepository walletTransactionRepository;

    private final ApplicationEventPublisher eventPublisher;

    public TransferUseCase(WalletRepository walletRepository, WalletTransactionRepository walletTransactionRepository,
                           ApplicationEventPublisher eventPublisher) {
        this.walletRepository = walletRepository;
        this.walletTransactionRepository = walletTransactionRepository;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public void execute(WalletId recipienWalletId, WalletId payerWalletId, BigDecimal amount) {

        if (payerWalletId.id().equals(recipienWalletId.id())) {
            throw new SelfTransferException("Não é possível transferir para a própria carteira.");
        }

        WalletId firstLockId;
        WalletId secondLockId;

        if (payerWalletId.id().compareTo(recipienWalletId.id()) < 0) {
            firstLockId = payerWalletId;
            secondLockId = recipienWalletId;
        } else {
            firstLockId = recipienWalletId;
            secondLockId = payerWalletId;
        }

        Wallet firstWallet = walletRepository.findByIdWithLock(firstLockId)
                .orElseThrow(() -> new ResourceNotFoundException("Carteira: " + firstLockId + " não encontrada."));

        Wallet secondWallet = walletRepository.findByIdWithLock(secondLockId)
                .orElseThrow(() -> new ResourceNotFoundException("Carteira: " + secondLockId + " não encontrada."));

        Wallet payerWallet = firstWallet.getId().equals(payerWalletId) ? firstWallet : secondWallet;
        Wallet recipientWallet = firstWallet.getId().equals(recipienWalletId) ? firstWallet : secondWallet;

        payerWallet.withdraw(amount);
        recipientWallet.deposit(amount);

        walletRepository.save(payerWallet);
        walletRepository.save(recipientWallet);

        WalletTransaction payerTransaction = new WalletTransaction(payerWallet.getId(), recipientWallet.getId(),
                TransactionType.TRANSFER_OUT, amount, payerWallet.getBalance());

        walletTransactionRepository.save(payerTransaction);

        WalletTransaction recipientTransaction = new WalletTransaction(recipientWallet.getId(), payerWallet.getId(),
                TransactionType.TRANSFER_IN, amount, recipientWallet.getBalance());

        walletTransactionRepository.save(recipientTransaction);

        eventPublisher.publishEvent(new TransferCompletedEvent(
                payerTransaction.getId().id(),
                payerWallet.getUserId().id(),
                recipientWallet.getUserId().id(),
                amount
        ));
    }
}
