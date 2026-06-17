package com.github.gabrielsmartins.wallet.application.useCase;

import com.github.gabrielsmartins.wallet.application.output.BalanceOutput;
import com.github.gabrielsmartins.wallet.domain.exception.ResourceNotFoundException;
import com.github.gabrielsmartins.wallet.domain.model.Wallet;
import com.github.gabrielsmartins.wallet.domain.repository.WalletRepository;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class GetWalletBalanceUseCase {

    private final WalletRepository walletRepository;

    public GetWalletBalanceUseCase(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @Transactional(readOnly = true)
    public BalanceOutput execute(WalletId id) {

        Wallet wallet = walletRepository.findByIdWithMock(id)
                .orElseThrow(() -> new ResourceNotFoundException("Carteira: " + id.id() + "não encontrada."));

        return BalanceOutput.from(wallet);
    }
}
