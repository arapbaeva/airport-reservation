package kg.edu.alatoo.airportreservation.repository;

import kg.edu.alatoo.airportreservation.model.Airport;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AirportRepository extends JpaRepository<Airport, Long> {
}