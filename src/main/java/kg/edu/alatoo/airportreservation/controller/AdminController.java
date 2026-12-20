package kg.edu.alatoo.airportreservation.controller;

import kg.edu.alatoo.airportreservation.model.Flight;
import kg.edu.alatoo.airportreservation.service.FlightService;
import kg.edu.alatoo.airportreservation.service.TicketService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final FlightService flightService;
    private final TicketService ticketService;

    public AdminController(FlightService flightService, TicketService ticketService) {
        this.flightService = flightService;
        this.ticketService = ticketService;
    }

    // Панель администратора: управление рейсами и просмотр всех билетов
    @GetMapping
    public String adminDashboard(Model model) {
        model.addAttribute("flights", flightService.getAllFlights(null));
        model.addAttribute("airports", flightService.getAllAirports());
        model.addAttribute("tickets", ticketService.getAllTickets());
        model.addAttribute("newFlight", new Flight());
        return "admin";
    }

    // Создание нового рейса
    @PostMapping("/flights")
    public String createFlight(@ModelAttribute Flight newFlight, @RequestParam Long airportId) {
        flightService.createFlight(newFlight, airportId);
        return "redirect:/admin";
    }

    // Удаление рейса
    @PostMapping("/flights/{id}/delete")
    public String deleteFlight(@PathVariable Long id) {
        flightService.deleteFlight(id);
        return "redirect:/admin";
    }

    // Отмена билета администратором
    @PostMapping("/tickets/{id}/cancel")
    public String adminCancelTicket(@PathVariable Long id) {
        ticketService.cancelTicket(id);
        return "redirect:/admin";
    }
}