package com.github.gabrielsmartins.wallet.application.useCase;

import com.github.gabrielsmartins.wallet.application.input.CreateUserInput;
import com.github.gabrielsmartins.wallet.application.output.UserOutput;
import com.github.gabrielsmartins.wallet.domain.model.User;
import com.github.gabrielsmartins.wallet.domain.model.Wallet;
import com.github.gabrielsmartins.wallet.domain.repository.UserRepository;
import com.github.gabrielsmartins.wallet.domain.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CreateUserUseCase {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;

    public CreateUserUseCase(UserRepository userRepository, WalletRepository walletRepository) {
        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
    }

    @Transactional
    public UserOutput execute(CreateUserInput input) {

        User user = new User(input.name(), input.email(), input.password());
        user = userRepository.save(user);

        Wallet wallet = new Wallet(user.getId());
        walletRepository.save(wallet);

        return UserOutput.from(user);
    }
}
