package com.github.gabrielsmartins.wallet.application.useCase;

import com.github.gabrielsmartins.wallet.application.output.BalanceOutput;
import com.github.gabrielsmartins.wallet.domain.enums.TransactionType;
import com.github.gabrielsmartins.wallet.domain.exception.ResourceNotFoundException;
import com.github.gabrielsmartins.wallet.domain.model.WalletTransaction;
import com.github.gabrielsmartins.wallet.domain.repository.WalletRepository;
import com.github.gabrielsmartins.wallet.domain.repository.WalletTransactionRepository;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class DepositUseCase {
    private final WalletRepository walletRepository;
    private final WalletTransactionRepository walletTransactionRepository;

    public DepositUseCase(WalletRepository walletRepository, WalletTransactionRepository walletTransactionRepository) {
        this.walletRepository = walletRepository;
        this.walletTransactionRepository = walletTransactionRepository;
    }

    @Transactional
    public BalanceOutput execute(WalletId walletId, BigDecimal amount) {
        var wallet = walletRepository.findByIdWithLock(walletId)
                .orElseThrow(() -> new ResourceNotFoundException("Carteira: " + walletId.id() + " não encontrada."));

        wallet.deposit(amount);
        walletRepository.save(wallet);

        WalletTransaction walletTransaction = new WalletTransaction(wallet.getId(), TransactionType.DEPOSIT,
                amount, wallet.getBalance());

        walletTransactionRepository.save(walletTransaction);

        return BalanceOutput.from(wallet);
    }
}
