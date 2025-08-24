package com.example.ra.controller;

import com.example.ra.model.entity.Customer;
import com.example.ra.service.CustomerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private CustomerService customerService;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("customer", new Customer());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute Customer customer, Model model) {
        try {
            customerService.register(customer);
            model.addAttribute("success", "Đăng ký thành công, vui lòng đăng nhập!");
            return "login";
        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "register";
        }
    }


    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }


    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        Model model) {
        Customer customer = customerService.login(username, password);
        if (customer == null) {
            model.addAttribute("error", "Sai username hoặc password!");
            return "login";
        }
        session.setAttribute("loggedInUser", customer);

        if (customer.getRole() == Customer.Role.ADMIN) {
            return "redirect:/buses";
        } else {
            return "redirect:/home";
        }
    }


    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/auth/login";
    }
}