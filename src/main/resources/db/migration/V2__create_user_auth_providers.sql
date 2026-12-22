CREATE TABLE user_auth_providers
(
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id        BIGINT       NOT NULL,
    provider       VARCHAR(20)  NOT NULL,
    provider_id    VARCHAR(255) NOT NULL,
    provider_email VARCHAR(150),
    created_at     DATETIME(6) NOT NULL,
    updated_at     DATETIME(6) NOT NULL,
    CONSTRAINT fk_user_auth_provider_user
        FOREIGN KEY (user_id)
            REFERENCES users (id)
            ON DELETE CASCADE,
    CONSTRAINT uk_provider_identity
        UNIQUE (provider, provider_id),
    CONSTRAINT uk_user_provider
        UNIQUE (user_id, provider)
);