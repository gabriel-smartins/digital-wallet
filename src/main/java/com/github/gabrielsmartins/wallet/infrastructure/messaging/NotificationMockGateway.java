package com.github.gabrielsmartins.wallet.infrastructure.messaging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificationMockGateway implements NotificationGateway {

    private static final Logger logger = LoggerFactory.getLogger(NotificationMockGateway.class);

    public void send(String email, String message) {

        if (Math.random() < 0.5) {
            throw new RuntimeException("External Notification Service is Down (Timeout)");
        }

        logger.info("✅ [MOCK] Email enviado para: " + email + " | Mensagem: " + message);
    }


}
