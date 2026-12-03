CREATE TABLE destinations (
    id                 BIGINT       NOT NULL AUTO_INCREMENT,
    name               VARCHAR(120) NOT NULL,
    slug               VARCHAR(140) NOT NULL,
    region             VARCHAR(120) NOT NULL,
    country            VARCHAR(80)  NOT NULL DEFAULT 'India',
    short_description  VARCHAR(280) NOT NULL,
    description        TEXT,
    best_time_to_visit VARCHAR(120),
    image_url          VARCHAR(500),
    featured           BOOLEAN      NOT NULL DEFAULT FALSE,
    created_at         TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at         TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    PRIMARY KEY (id),
    UNIQUE KEY uk_destinations_slug (slug),
    KEY idx_destinations_featured (featured)
);
