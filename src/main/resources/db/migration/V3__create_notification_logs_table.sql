CREATE TABLE notification_logs
(
    id              UUID PRIMARY KEY      DEFAULT gen_random_uuid(),
    transfer_id     UUID         NOT NULL,
    recipient_email VARCHAR(150) NOT NULL,
    status          VARCHAR(20)  NOT NULL,
    attempt         INT          NOT NULL DEFAULT 1,
    error_message   TEXT,
    created_at      TIMESTAMP    NOT NULL DEFAULT now()
);