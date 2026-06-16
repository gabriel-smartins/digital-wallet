CREATE TABLE wallets
(
    id         UUID PRIMARY KEY        DEFAULT gen_random_uuid(),
    user_id    UUID           NOT NULL UNIQUE REFERENCES users (id),
    balance    NUMERIC(15, 2) NOT NULL DEFAULT 0.00,
    version    BIGINT         NOT NULL DEFAULT 0,
    created_at TIMESTAMP      NOT NULL DEFAULT now()
);

CREATE TABLE wallet_transactions
(
    id                UUID PRIMARY KEY        DEFAULT gen_random_uuid(),
    wallet_id         UUID           NOT NULL REFERENCES wallets (id),
    type              VARCHAR(20)    NOT NULL,
    amount            NUMERIC(15, 2) NOT NULL,
    balance_after     NUMERIC(15, 2) NOT NULL,
    related_wallet_id UUID,
    created_at        TIMESTAMP      NOT NULL DEFAULT now()
);