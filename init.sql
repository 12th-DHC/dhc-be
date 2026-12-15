CREATE DATABASE IF NOT EXISTS dhc CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE dhc;

CREATE TABLE IF NOT EXISTS btl_admin (
    admin_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    admin_username VARCHAR(255) UNIQUE,
    admin_password VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS btl_room (
    room_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    room_number INT NOT NULL UNIQUE,
    a_email VARCHAR(255),
    b_email VARCHAR(255),
    a_name VARCHAR(255),
    b_name VARCHAR(255),
    room_password VARCHAR(255) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS refresh_token (
    refresh_token_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    admin_id BIGINT,
    room_id BIGINT,
    token VARCHAR(255) CHARACTER SET ascii COLLATE ascii_bin NOT NULL UNIQUE,
    expiration DATETIME(6) NOT NULL,
    CONSTRAINT fk_refresh_token_admin FOREIGN KEY (admin_id) REFERENCES btl_admin (admin_id),
    CONSTRAINT fk_refresh_token_room FOREIGN KEY (room_id) REFERENCES btl_room (room_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS tbl_cleaning_check (
    cleaning_check_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    room_id BIGINT NOT NULL,
    check_date DATE NOT NULL,
    passed BIT(1) NOT NULL,
    a_passed BIT(1) NOT NULL,
    b_passed BIT(1) NOT NULL,
    CONSTRAINT fk_cleaning_check_room FOREIGN KEY (room_id) REFERENCES btl_room (room_id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS btl_CleaningCheck (
    record_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    date DATE NOT NULL,
    room_number INT NOT NULL,
    a_passed BIT(1) NOT NULL,
    a_notpass_reason VARCHAR(255),
    a_ind_passed BIT(1),
    a_ind_notpass_reason VARCHAR(255),
    b_passed BIT(1) NOT NULL,
    b_notpass_reason VARCHAR(255),
    b_ind_passed BIT(1),
    b_ind_notpass_reason VARCHAR(255),
    FOREIGN KEY (room_number) REFERENCES btl_room (room_number)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS btl_all_cleaning_check (
    record_id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    date DATE NOT NULL,
    room_number INT NOT NULL,
    a_passed BIT(1) NOT NULL,
    a_notpass_reason VARCHAR(255),
    a_ind_passed BIT(1),
    a_ind_notpass_reason VARCHAR(255),
    b_passed BIT(1) NOT NULL,
    b_notpass_reason VARCHAR(255),
    b_ind_passed BIT(1),
    b_ind_notpass_reason VARCHAR(255),
    FOREIGN KEY (room_number) REFERENCES btl_room (room_number)
) ENGINE=InnoDB;

-- Local seed accounts. Each account's initial password is 1234.
SET @password_hash = '$2a$10$92IXUNpkjO0rOQ5byMi.YeMKfpbqUZxWNVd4bCJAacHI2rRS6Mj9.';

INSERT INTO btl_admin (admin_username, admin_password)
SELECT seed.admin_username, @password_hash
FROM (
    SELECT 'admin01' AS admin_username
    UNION ALL SELECT 'admin02'
    UNION ALL SELECT 'admin03'
    UNION ALL SELECT 'admin04'
) AS seed
WHERE NOT EXISTS (
    SELECT 1 FROM btl_admin AS admin
    WHERE admin.admin_username = seed.admin_username
);

-- Room counts by floor mirror ResetService.
INSERT INTO btl_room (room_number, room_password)
WITH RECURSIVE floors (floor_number, room_count) AS (
    SELECT 1, 9 UNION ALL SELECT 2, 22 UNION ALL SELECT 3, 27
    UNION ALL SELECT 4, 23 UNION ALL SELECT 5, 18
), rooms (room_number, last_room) AS (
    SELECT floor_number * 100 + 1, floor_number * 100 + room_count
    FROM floors
    UNION ALL
    SELECT room_number + 1, last_room FROM rooms WHERE room_number < last_room
)
SELECT rooms.room_number, @password_hash
FROM rooms
WHERE NOT EXISTS (
    SELECT 1 FROM btl_room AS existing WHERE existing.room_number = rooms.room_number
);


