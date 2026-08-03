package com.github.gabrielsmartins.wallet.infrastructure.messaging;

public interface NotificationGateway {

    void send(String email, String message);
}
