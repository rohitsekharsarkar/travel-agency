-- Booking module. No foreign keys to users or destinations on purpose:
-- when Booking becomes its own service, those tables will be in other databases.
CREATE TABLE bookings (
    id               BIGINT         NOT NULL AUTO_INCREMENT,
    user_id          BIGINT         NOT NULL,
    destination_id   BIGINT         NOT NULL,
    destination_name VARCHAR(120)   NOT NULL,
    start_date       DATE           NOT NULL,
    end_date         DATE           NOT NULL,
    travellers       INT            NOT NULL,
    total_amount     DECIMAL(12, 2) NOT NULL,
    status           VARCHAR(20)    NOT NULL,
    created_at       TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    KEY idx_bookings_user (user_id)
);
