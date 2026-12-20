package kg.edu.alatoo.airportreservation.service;

import kg.edu.alatoo.airportreservation.exception.BusinessRuleException;
import kg.edu.alatoo.airportreservation.exception.ResourceNotFoundException;
import kg.edu.alatoo.airportreservation.model.Flight;
import kg.edu.alatoo.airportreservation.model.ServiceOption;
import kg.edu.alatoo.airportreservation.model.Ticket;
import kg.edu.alatoo.airportreservation.repository.FlightRepository;
import kg.edu.alatoo.airportreservation.repository.ServiceOptionRepository;
import kg.edu.alatoo.airportreservation.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class TicketService {

    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;
    private final ServiceOptionRepository serviceOptionRepository;

    public TicketService(TicketRepository ticketRepository,
                         FlightRepository flightRepository,
                         ServiceOptionRepository serviceOptionRepository) {
        this.ticketRepository = ticketRepository;
        this.flightRepository = flightRepository;
        this.serviceOptionRepository = serviceOptionRepository;
    }

    public List<Ticket> getAllTickets() {
        return ticketRepository.findAll();
    }

    public List<Ticket> getTicketsByPassport(String passportNumber) {
        return ticketRepository.findByPassportNumber(passportNumber);
    }

    public List<ServiceOption> getAllServiceOptions() {
        return serviceOptionRepository.findAll();
    }

    @Transactional
    public Ticket bookTicket(Long flightId, String passengerName, String passportNumber, List<Long> serviceIds) {
        Flight flight = flightRepository.findById(flightId)
                .orElseThrow(() -> new ResourceNotFoundException("Flight not found."));

        if (flight.getAvailableSeats() <= 0) {
            throw new BusinessRuleException("No available seats left on flight " + flight.getFlightNumber());
        }

        String normalizedPassport = passportNumber.trim().toUpperCase();
        boolean alreadyBooked = ticketRepository.existsByFlightIdAndPassportNumberAndStatus(
                flightId, normalizedPassport, "BOOKED"
        );
        if (alreadyBooked) {
            throw new BusinessRuleException("Passenger with passport " + normalizedPassport + " already has an active ticket for this flight.");
        }

        BigDecimal totalPrice = flight.getBasePrice();
        Set<ServiceOption> selectedServices = new HashSet<>();

        if (serviceIds != null && !serviceIds.isEmpty()) {
            List<ServiceOption> options = serviceOptionRepository.findAllById(serviceIds);
            for (ServiceOption option : options) {
                selectedServices.add(option);
                totalPrice = totalPrice.add(option.getPrice());
            }
        }

        flight.setAvailableSeats(flight.getAvailableSeats() - 1);
        flightRepository.save(flight);

        Ticket ticket = new Ticket();
        ticket.setPassengerName(passengerName.trim());
        ticket.setPassportNumber(normalizedPassport);
        ticket.setFlight(flight);
        ticket.setServices(selectedServices);
        ticket.setTotalPrice(totalPrice);
        ticket.setStatus("BOOKED");

        return ticketRepository.save(ticket);
    }

    @Transactional
    public void cancelTicket(Long ticketId) {
        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Ticket not found."));

        if ("CANCELLED".equals(ticket.getStatus())) {
            throw new BusinessRuleException("Ticket is already cancelled.");
        }

        ticket.setStatus("CANCELLED");
        ticketRepository.save(ticket);

        Flight flight = ticket.getFlight();
        flight.setAvailableSeats(flight.getAvailableSeats() + 1);
        flightRepository.save(flight);
    }
}
