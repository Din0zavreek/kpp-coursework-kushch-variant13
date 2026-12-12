CREATE DATABASE IF NOT EXISTS hotel_requests CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE hotel_requests;

CREATE TABLE IF NOT EXISTS room (
                                    id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                    room_number VARCHAR(20) NOT NULL UNIQUE,
    category VARCHAR(100) NOT NULL,
    floor INT NOT NULL,
    equipment TEXT
    );

CREATE TABLE IF NOT EXISTS specialist (
                                          id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                          full_name VARCHAR(150) NOT NULL,
    specialization VARCHAR(100) NOT NULL,
    phone VARCHAR(30) NOT NULL
    );

CREATE TABLE IF NOT EXISTS request (
                                       id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                       room_id BIGINT NOT NULL,
                                       specialist_id BIGINT,
                                       description TEXT NOT NULL,
                                       state VARCHAR(30) NOT NULL,
    f1 DOUBLE NOT NULL,
    f2 DOUBLE NOT NULL,
    f3 DOUBLE NOT NULL,
    priority_index DOUBLE NOT NULL,
    FOREIGN KEY (room_id) REFERENCES room(id) ON DELETE CASCADE,
    FOREIGN KEY (specialist_id) REFERENCES specialist(id) ON DELETE SET NULL
    );

CREATE TABLE IF NOT EXISTS execution_record (
                                                id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                                request_id BIGINT NOT NULL,
                                                report_details TEXT NOT NULL,
                                                completed_date VARCHAR(20) NOT NULL,
    FOREIGN KEY (request_id) REFERENCES request(id) ON DELETE CASCADE
    );

INSERT INTO room (id, room_number, category, floor, equipment)
SELECT 1, '101', 'Стандарт', 1, 'Кондиціонер Toshiba, Міні-бар'
    WHERE NOT EXISTS (SELECT 1 FROM room WHERE id = 1);

INSERT INTO room (id, room_number, category, floor, equipment)
SELECT 2, '205', 'Люкс', 2, 'Телевізор Samsung 43", Сейф, Кондиціонер'
    WHERE NOT EXISTS (SELECT 1 FROM room WHERE id = 2);

INSERT INTO specialist (id, full_name, specialization, phone)
SELECT 1, 'Іван Петренко', 'Сантехніка', '+380501112233'
    WHERE NOT EXISTS (SELECT 1 FROM specialist WHERE id = 1);

INSERT INTO specialist (id, full_name, specialization, phone)
SELECT 2, 'Олег Сидоренко', 'Електрика', '+380673334455'
    WHERE NOT EXISTS (SELECT 1 FROM specialist WHERE id = 2);

-- Контрольний розрахунок: 0.40*80 + 0.35*85 + 0.25*74 = 80.25
INSERT INTO request (id, room_id, specialist_id, description, state, f1, f2, f3, priority_index)
SELECT 1, 1, 1, 'Протікає кран у ванній кімнаті', 'НОВА', 70.0, 60.0, 50.0, 61.5
    WHERE NOT EXISTS (SELECT 1 FROM request WHERE id = 1);

INSERT INTO request (id, room_id, specialist_id, description, state, f1, f2, f3, priority_index)
SELECT 2, 2, 2, 'Не працює кондиціонер', 'ПРИЗНАЧЕНА', 80.0, 85.0, 74.0, 80.25
    WHERE NOT EXISTS (SELECT 1 FROM request WHERE id = 2);

INSERT INTO execution_record (id, request_id, report_details, completed_date)
SELECT 1, 1, 'очікує виконання', '2026-10-20'
    WHERE NOT EXISTS (SELECT 1 FROM execution_record WHERE id = 1);

INSERT INTO execution_record (id, request_id, report_details, completed_date)
SELECT 2, 2, 'призначено фахівця, очікує виїзду', '2026-10-19'
    WHERE NOT EXISTS (SELECT 1 FROM execution_record WHERE id = 2);