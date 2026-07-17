package com.github.gabrielsmartins.wallet.infrastructure.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.github.gabrielsmartins.wallet.domain.exception.ResourceNotFoundException;
import com.github.gabrielsmartins.wallet.domain.repository.WalletRepository;
import com.github.gabrielsmartins.wallet.domain.valueObject.UserId;
import com.github.gabrielsmartins.wallet.domain.valueObject.WalletId;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.UUID;

@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;

    private final WalletRepository walletRepository;

    public TokenService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public String generateToken(UserId userId) {
        Algorithm algorithm = Algorithm.HMAC256(secret);

        var walletId = getWalletId(userId);

        try {
            return JWT.create()
                    .withIssuer("digital-wallet-api")
                    .withSubject(userId.id().toString())
                    .withClaim("walletId", walletId.toString())
                    .withExpiresAt(expirationDate())
                    .sign(algorithm);
        } catch (JWTCreationException exception) {
            throw new RuntimeException("Error on generating JWT Token", exception);
        }
    }

    public String getSubject(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);

            return JWT.require(algorithm)
                    .withIssuer("digital-wallet-api")
                    .build()
                    .verify(token)
                    .getSubject();
        } catch (JWTVerificationException exception) {
            return null;
        }
    }

    public String getWalletIdFromToken(String token) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.require(algorithm)
                    .withIssuer("digital-wallet-api")
                    .build()
                    .verify(token)
                    .getClaim("walletId")
                    .asString();
        } catch (JWTVerificationException exception) {
            return "";
        }
    }

    private Instant expirationDate() {
        return LocalDateTime.now().plusMinutes(15).toInstant(ZoneOffset.of("-03:00"));
    }

    private UUID getWalletId(UserId userId) {
        var walletByUser = walletRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("This user does not have a wallet."));

        return walletByUser.getId().id();
    }

}
