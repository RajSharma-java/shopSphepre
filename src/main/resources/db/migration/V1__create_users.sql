CREATE TABLE users
(
    id             BIGINT AUTO_INCREMENT PRIMARY KEY,
    email          VARCHAR(150) UNIQUE,
    phone          VARCHAR(20) UNIQUE,
    password_hash  VARCHAR(255),
    user_status    VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    role           VARCHAR(20) NOT NULL DEFAULT 'USER',
    email_verified BOOLEAN     NOT NULL DEFAULT FALSE,
    phone_verified BOOLEAN     NOT NULL DEFAULT FALSE,
    created_at     DATETIME(6)  NOT NULL,
    updated_at     DATETIME(6)  NOT NULL,
    CONSTRAINT chk_user_identifier
        CHECK (email IS NOT NULL OR phone IS NOT NULL)
);