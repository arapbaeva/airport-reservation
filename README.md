Airport Ticket Reservation System
A full-stack web application built with Spring Boot 3.4.1, Spring Data JPA, H2 Database, and Thymeleaf for managing flight schedules and passenger ticket reservations.
Features
Client Portal (/):
View all available flights with real-time seat availability.
Filter flights by destination city.
Book tickets with optional extra services (ServiceOption) and automatic total price calculation.
View and cancel active reservations by passport number (/my-tickets).
Admin Dashboard (/admin):
Create new flights linked to origin airports (Airport).
Delete existing flights and manage all passenger reservations.
Business Rules & Validation:
Prevents overbooking when availableSeats == 0.
Prevents duplicate active bookings (BOOKED) for the same passenger passport on the same flight.
Automatically restores seat capacity upon ticket cancellation.
Endpoints
GET / — Home page displaying all flights with optional destination filter.
GET /book/{flightId} — Booking form for a specific flight with extra service options.
POST /book — Submit a new ticket reservation.
GET /my-tickets — Search and view reservations by passenger passport number.
POST /tickets/{id}/cancel — Cancel an active ticket reservation and restore seat availability.
GET /admin — Admin dashboard for managing flights and viewing all tickets.
POST /admin/flights — Create a new flight.
POST /admin/flights/{id}/delete — Delete a flight.
Database Schema & Relationships
1:N (One-to-Many): Airport → Flight (an origin airport operates multiple flights).
1:N (One-to-Many): Flight → Ticket (a flight has multiple booked tickets).
N:M (Many-to-Many): Ticket ↔ ServiceOption via ticket_services join table (baggage, meal, priority boarding, etc.).
How to Run
Ensure Java 17+ and Maven 3.x are installed.
Run the application:
mvn spring-boot:run