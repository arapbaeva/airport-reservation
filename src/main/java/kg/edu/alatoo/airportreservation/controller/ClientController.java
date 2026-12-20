package kg.edu.alatoo.airportreservation.controller;

import kg.edu.alatoo.airportreservation.service.FlightService;
import kg.edu.alatoo.airportreservation.service.TicketService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ClientController {

    private final FlightService flightService;
    private final TicketService ticketService;

    public ClientController(FlightService flightService, TicketService ticketService) {
        this.flightService = flightService;
        this.ticketService = ticketService;
    }

    // Главная страница: список рейсов и поиск по городу
    @GetMapping("/")
    public String home(@RequestParam(required = false) String destination, Model model) {
        model.addAttribute("flights", flightService.getAllFlights(destination));
        model.addAttribute("destination", destination);
        return "index";
    }

    // Страница бронирования конкретного рейса
    @GetMapping("/book/{flightId}")
    public String showBookingForm(@PathVariable Long flightId, Model model) {
        model.addAttribute("flight", flightService.getFlightById(flightId));
        model.addAttribute("services", ticketService.getAllServiceOptions());
        return "book";
    }

    // Обработка покупки билета
    @PostMapping("/book")
    public String bookTicket(@RequestParam Long flightId,
                             @RequestParam String passengerName,
                             @RequestParam String passportNumber,
                             @RequestParam(required = false) List<Long> serviceIds) {
        ticketService.bookTicket(flightId, passengerName, passportNumber, serviceIds);
        return "redirect:/my-tickets?passport=" + passportNumber.trim().toUpperCase();
    }

    // Страница "Мои билеты" (поиск по номеру паспорта)
    @GetMapping("/my-tickets")
    public String myTickets(@RequestParam(required = false) String passport, Model model) {
        if (passport != null && !passport.isBlank()) {
            model.addAttribute("tickets", ticketService.getTicketsByPassport(passport.trim().toUpperCase()));
            model.addAttribute("passport", passport.trim().toUpperCase());
        }
        return "my-tickets";
    }

    // Отмена билета пассажиром
    @PostMapping("/tickets/{id}/cancel")
    public String cancelTicket(@PathVariable Long id, @RequestParam String passport) {
        ticketService.cancelTicket(id);
        return "redirect:/my-tickets?passport=" + passport;
    }
}
