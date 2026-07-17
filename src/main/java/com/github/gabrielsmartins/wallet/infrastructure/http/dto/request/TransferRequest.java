package com.github.gabrielsmartins.wallet.infrastructure.http.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.UUID;

public record TransferRequest(

        @NotNull(message = "You must do transfer for someone.")
        UUID recipientId,

        @Positive(message = "amount must be greater than zero.")
        BigDecimal amount) {
}
