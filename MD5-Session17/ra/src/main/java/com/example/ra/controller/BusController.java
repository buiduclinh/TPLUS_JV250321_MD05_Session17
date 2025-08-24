package com.example.ra.controller;

import com.example.ra.model.entity.Bus;
import com.example.ra.model.entity.Customer;
import com.example.ra.service.BusService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/buses")
public class BusController {

    @Autowired
    private BusService busService;

    private boolean isAdmin(HttpSession session) {
        Customer user = (Customer) session.getAttribute("loggedInUser");
        return user != null && user.getRole() == Customer.Role.ADMIN;
    }

    @GetMapping
    public String listBuses(Model model, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }
        model.addAttribute("buses", busService.getAll());
        return "busList";
    }

    @GetMapping("/add")
    public String showAddForm(Model model, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }
        model.addAttribute("bus", new Bus());
        model.addAttribute("types", Bus.TypeSeat.values());
        return "addBus";
    }

    @PostMapping("/add")
    public String addBus(@ModelAttribute Bus bus, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }
        busService.save(bus);
        return "redirect:/buses";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }
        Bus bus = busService.findById(id);
        if (bus == null) {
            return "redirect:/buses";
        }
        model.addAttribute("bus", bus);
        model.addAttribute("types", Bus.TypeSeat.values());
        return "editBus";
    }

    @PostMapping("/edit/{id}")
    public String editBus(@PathVariable Long id, @ModelAttribute Bus bus, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }
        bus.setId(id);
        busService.save(bus);
        return "redirect:/buses";
    }

    @GetMapping("/delete/{id}")
    public String deleteBus(@PathVariable Long id, HttpSession session) {
        if (!isAdmin(session)) {
            return "redirect:/auth/login";
        }
        busService.delete(id);
        return "redirect:/buses";
    }
}