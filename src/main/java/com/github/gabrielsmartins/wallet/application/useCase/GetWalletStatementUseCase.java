package com.github.gabrielsmartins.wallet.application.useCase;

import com.github.gabrielsmartins.wallet.application.output.WalletTransactionsOutput;
import com.github.gabrielsmartins.wallet.domain.model.WalletTransaction;
import com.github.gabrielsmartins.wallet.domain.repository.WalletTransactionRepository;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GetWalletStatementUseCase {

    private final WalletTransactionRepository walletTransactionRepository;

    public GetWalletStatementUseCase(WalletTransactionRepository walletTransactionRepository) {
        this.walletTransactionRepository = walletTransactionRepository;
    }

    @Transactional(readOnly = true)
    public Page<WalletTransactionsOutput> execute(WalletId id, Pageable pageable) {

        Page<WalletTransaction> walletTransactions = walletTransactionRepository.findAllByWalletId(id, pageable);

        return walletTransactions.map(WalletTransactionsOutput::from);
    }
}
