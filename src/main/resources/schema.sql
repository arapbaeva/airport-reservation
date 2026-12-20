DROP TABLE IF EXISTS ticket_services;
DROP TABLE IF EXISTS tickets;
DROP TABLE IF EXISTS service_options;
DROP TABLE IF EXISTS flights;
DROP TABLE IF EXISTS airports;

CREATE TABLE airports (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    code VARCHAR(10) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    city VARCHAR(100) NOT NULL
);

CREATE TABLE flights (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    flight_number VARCHAR(20) NOT NULL UNIQUE,
    origin_airport_id BIGINT NOT NULL,
    destination_city VARCHAR(100) NOT NULL,
    departure_time VARCHAR(50) NOT NULL,
    base_price DECIMAL(10, 2) NOT NULL,
    total_seats INT NOT NULL,
    available_seats INT NOT NULL,
    CONSTRAINT fk_flight_airport FOREIGN KEY (origin_airport_id) REFERENCES airports(id)
);

CREATE TABLE service_options (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL
);

CREATE TABLE tickets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    passenger_name VARCHAR(100) NOT NULL,
    passport_number VARCHAR(50) NOT NULL,
    flight_id BIGINT NOT NULL,
    total_price DECIMAL(10, 2) NOT NULL,
    status VARCHAR(20) NOT NULL,
    CONSTRAINT fk_ticket_flight FOREIGN KEY (flight_id) REFERENCES flights(id)
);

CREATE TABLE ticket_services (
    ticket_id BIGINT NOT NULL,
    service_id BIGINT NOT NULL,
    PRIMARY KEY (ticket_id, service_id),
    CONSTRAINT fk_ts_ticket FOREIGN KEY (ticket_id) REFERENCES tickets(id) ON DELETE CASCADE,
    CONSTRAINT fk_ts_service FOREIGN KEY (service_id) REFERENCES service_options(id)
);