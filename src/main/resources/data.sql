INSERT INTO airports (code, name, city) VALUES ('FRU', 'Manas International Airport', 'Bishkek');
INSERT INTO airports (code, name, city) VALUES ('OSS', 'Osh International Airport', 'Osh');

INSERT INTO flights (flight_number, origin_airport_id, destination_city, departure_time, base_price, total_seats, available_seats)
VALUES ('QH-101', 1, 'Istanbul', '2026-12-20 08:30', 250.00, 100, 5);

INSERT INTO flights (flight_number, origin_airport_id, destination_city, departure_time, base_price, total_seats, available_seats)
VALUES ('FZ-702', 1, 'Dubai', '2026-12-21 14:15', 320.00, 120, 12);

INSERT INTO flights (flight_number, origin_airport_id, destination_city, departure_time, base_price, total_seats, available_seats)
VALUES ('TK-345', 2, 'Ankara', '2026-12-22 19:00', 210.00, 80, 1);

INSERT INTO service_options (name, price) VALUES ('Extra Baggage (20kg)', 35.00);
INSERT INTO service_options (name, price) VALUES ('In-flight Meal', 15.00);
INSERT INTO service_options (name, price) VALUES ('Priority Boarding', 20.00);







