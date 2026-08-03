package com.github.gabrielsmartins.wallet.infrastructure.messaging;

import com.github.gabrielsmartins.wallet.domain.exception.ResourceNotFoundException;
import com.github.gabrielsmartins.wallet.domain.repository.UserRepository;
import com.github.gabrielsmartins.wallet.domain.valueObject.UserId;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class NotificationWorker {

    private final NotificationMockGateway notificationMockGateway;
    private final NotificationLogService notificationLogService;
    private final UserRepository userRepository;

    public NotificationWorker(NotificationMockGateway notificationMockGateway, NotificationLogService notificationLogService, UserRepository userRepository) {
        this.notificationMockGateway = notificationMockGateway;
        this.notificationLogService = notificationLogService;
        this.userRepository = userRepository;
    }

    @RabbitListener(queues = RabbitMQConfig.NOTIFICATION_QUEUE)
    public void processNotification(TransferCompletedEvent event) {

        String payerEmail = userRepository.findById(new UserId(event.payerId()))
                .orElseThrow(() -> new ResourceNotFoundException("Payer not found")).getEmail();

        String recipientEmail = userRepository.findById(new UserId(event.payeeId()))
                .orElseThrow(() -> new ResourceNotFoundException("Recipient not found")).getEmail();

        processSingleNotification(
                event.transferId(),
                payerEmail,
                "Sua transferência de R$ " + event.amount() + " foi enviada com sucesso."
        );

        processSingleNotification(
                event.transferId(),
                recipientEmail,
                "Você recebeu uma transferência de R$ " + event.amount() + "."
        );


    }

    private void processSingleNotification(UUID transferId, String email, String message) {
        try {

            notificationMockGateway.send(email, message);

            notificationLogService.registerAttempt(transferId, email, "SENT", null);

        } catch (Exception e) {

            notificationLogService.registerAttempt(transferId, email, "FAILED", e.getMessage());

            throw e;
        }
    }
}
