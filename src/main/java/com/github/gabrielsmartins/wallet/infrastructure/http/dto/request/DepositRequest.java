package com.github.gabrielsmartins.wallet.infrastructure.http.dto.request;

import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record DepositRequest(

        @Positive(message = "amount must be greater than zero.")
        BigDecimal amount){
}
