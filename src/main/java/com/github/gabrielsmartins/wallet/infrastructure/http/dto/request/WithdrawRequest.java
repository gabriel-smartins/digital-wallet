package com.github.gabrielsmartins.wallet.infrastructure.http.dto.request;

import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record WithdrawRequest(

        @Positive
        BigDecimal amount) {
}
