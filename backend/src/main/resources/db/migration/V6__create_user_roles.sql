CREATE TABLE user_roles (
    id BIGINT NOT NULL AUTO_INCREMENT,
    role_name VARCHAR(20) NOT NULL,
    role_alias VARCHAR(20) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY uk_user_roles_role_name (role_name)
);

INSERT INTO user_roles (role_name, role_alias) VALUES 
('ADMIN', 'admin'),
('USER', 'user');


ALTER TABLE users
    ADD COLUMN role_id BIGINT NOT NULL DEFAULT 2 AFTER password_hash;

ALTER TABLE users
    ADD CONSTRAINT fk_users_role_id FOREIGN KEY (role_id) REFERENCES user_roles (id);
