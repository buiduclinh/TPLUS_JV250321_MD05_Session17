package com.example.ra.controller;


import com.example.ra.model.entity.Schedule;
import com.example.ra.repository.BusRepository;
import com.example.ra.service.ScheduleService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Controller
@RequiredArgsConstructor
@RequestMapping("/schedules")
public class ScheduleController {

    @Autowired
    private final BusRepository busRepository;
    private ScheduleService scheduleService;

    @GetMapping
    public String listSchedules(Model model) {
        model.addAttribute("schedules", scheduleService.getAllSchedules());
        return "scheduleList";
    }

    @GetMapping("/add")
    public String addScheduleForm(Model model) {
        model.addAttribute("schedule", new Schedule());
        model.addAttribute("buses", busRepository.findAll());
        return "addSchedule";
    }

    @PostMapping("/add")
    public String addSchedule(@ModelAttribute Schedule schedule,
                              @RequestParam("file") MultipartFile file) throws IOException {
        scheduleService.saveSchedule(schedule, file);
        return "redirect:/schedules";
    }

    @GetMapping("/delete/{id}")
    public String deleteSchedule(@PathVariable Long id) {
        scheduleService.deleteSchedule(id);
        return "redirect:/schedules";
    }
}