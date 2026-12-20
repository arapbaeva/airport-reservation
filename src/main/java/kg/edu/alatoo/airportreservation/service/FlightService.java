package kg.edu.alatoo.airportreservation.service;

import kg.edu.alatoo.airportreservation.exception.BusinessRuleException;
import kg.edu.alatoo.airportreservation.exception.ResourceNotFoundException;
import kg.edu.alatoo.airportreservation.model.Airport;
import kg.edu.alatoo.airportreservation.model.Flight;
import kg.edu.alatoo.airportreservation.repository.AirportRepository;
import kg.edu.alatoo.airportreservation.repository.FlightRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class FlightService {

    private final FlightRepository flightRepository;
    private final AirportRepository airportRepository;

    public FlightService(FlightRepository flightRepository, AirportRepository airportRepository) {
        this.flightRepository = flightRepository;
        this.airportRepository = airportRepository;
    }

    public List<Flight> getAllFlights(String destination) {
        if (destination != null && !destination.isBlank()) {
            return flightRepository.findByDestinationCityContainingIgnoreCase(destination.trim());
        }
        return flightRepository.findAll();
    }

    public Flight getFlightById(Long id) {
        return flightRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found with id: " + id));
    }

    public List<Airport> getAllAirports() {
        return airportRepository.findAll();
    }

    @Transactional
    public Flight createFlight(Flight flight, Long airportId) {
        if (flight.getBasePrice() == null || flight.getBasePrice().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessRuleException("Ticket base price must be greater than zero.");
        }
        if (flight.getTotalSeats() <= 0) {
            throw new BusinessRuleException("Total seats must be at least 1.");
        }
        Airport origin = airportRepository.findById(airportId)
                .orElseThrow(() -> new ResourceNotFoundException("Origin airport not found."));

        flight.setOriginAirport(origin);
        flight.setAvailableSeats(flight.getTotalSeats());
        return flightRepository.save(flight);
    }

    @Transactional
    public void deleteFlight(Long id) {
        Flight flight = getFlightById(id);
        flightRepository.delete(flight);
    }
}