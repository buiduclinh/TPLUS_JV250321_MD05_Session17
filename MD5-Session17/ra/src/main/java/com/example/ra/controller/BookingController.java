package com.example.ra.controller;

import com.example.ra.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bookings")
@RequiredArgsConstructor
public class BookingController {
    private BookingService bookingService;

    @PostMapping("/create")
    public String createBooking(@RequestParam Long scheduleId,
                                @RequestParam String customerName,
                                @RequestParam String phoneNumber,
                                @RequestParam int quantity,
                                Model model) {
        try {
            bookingService.createBooking(scheduleId, customerName, phoneNumber, quantity);
            return "redirect:/bookings/list";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "error";
        }
    }

    @GetMapping("/list")
    public String listBookings(Model model) {
        model.addAttribute("bookings", bookingService.getAllBookings());
        return "bookingList";
    }

    @PostMapping("/confirm/{id}")
    public String confirmBooking(@PathVariable Long id) {
        bookingService.confirmBooking(id);
        return "redirect:/bookings/list";
    }

    @PostMapping("/cancel/{id}")
    public String cancelBooking(@PathVariable Long id) {
        bookingService.cancelBooking(id);
        return "redirect:/bookings/list";
    }
}