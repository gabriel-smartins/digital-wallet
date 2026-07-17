package com.github.gabrielsmartins.wallet.infrastructure.http.config;

import com.github.gabrielsmartins.wallet.domain.model.User;
import com.github.gabrielsmartins.wallet.domain.model.Wallet;
import com.github.gabrielsmartins.wallet.domain.repository.UserRepository;
import com.github.gabrielsmartins.wallet.domain.repository.WalletRepository;
import com.github.gabrielsmartins.wallet.domain.valueObject.UserId;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

@Configuration
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final WalletRepository walletRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository, WalletRepository walletRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {

        String testEmail = "teste@wallet.com";

        if (userRepository.findByEmail(testEmail).isEmpty()) {

            String encodedPassword = passwordEncoder.encode("123456");

            UserId userId = new UserId();
            User testUser = new User(
                    userId,
                    "Usuário de Teste",
                    testEmail,
                    encodedPassword,
                    LocalDateTime.now()
            );

            userRepository.save(testUser);

            Wallet testWallet = new Wallet(userId);
            walletRepository.save(testWallet);

            System.out.println("=========================================================");
            System.out.println("USUÁRIO DE TESTE CRIADO COM SUCESSO!");
            System.out.println("E-mail: " + testEmail);
            System.out.println("Senha:  123456");
            System.out.println("Carteira ID: " + testWallet.getId().id());
            System.out.println("=========================================================");
        }
    }
}
