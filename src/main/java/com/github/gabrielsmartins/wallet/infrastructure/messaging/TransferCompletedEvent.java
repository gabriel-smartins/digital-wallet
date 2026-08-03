package com.github.gabrielsmartins.wallet.infrastructure.messaging;

import java.math.BigDecimal;
import java.util.UUID;

public record TransferCompletedEvent(UUID transferId, UUID payerId, UUID payeeId, BigDecimal amount) {
}
