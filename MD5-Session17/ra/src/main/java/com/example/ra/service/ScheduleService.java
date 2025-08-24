package com.example.ra.service;

import com.example.ra.model.entity.Schedule;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface ScheduleService {
    List<Schedule> getAllSchedules();

    Schedule getScheduleById(Long id);

    Schedule saveSchedule(Schedule schedule, MultipartFile file);

    void deleteSchedule(Long id);
}