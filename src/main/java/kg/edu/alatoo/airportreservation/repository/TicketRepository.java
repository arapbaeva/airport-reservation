package kg.edu.alatoo.airportreservation.repository;

import kg.edu.alatoo.airportreservation.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByPassportNumber(String passportNumber);
    boolean existsByFlightIdAndPassportNumberAndStatus(Long flightId, String passportNumber, String status);
}
