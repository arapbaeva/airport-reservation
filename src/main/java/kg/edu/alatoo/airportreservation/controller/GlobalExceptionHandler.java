package kg.edu.alatoo.airportreservation.controller;

import kg.edu.alatoo.airportreservation.exception.BusinessRuleException;
import kg.edu.alatoo.airportreservation.exception.ResourceNotFoundException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({BusinessRuleException.class, ResourceNotFoundException.class})
    public String handleCustomExceptions(RuntimeException ex, Model model) {
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }
}
