package com.example.ra.service.impl;

import com.cloudinary.Cloudinary;
import com.example.ra.model.entity.Bus;
import com.example.ra.model.entity.Schedule;
import com.example.ra.repository.BusRepository;
import com.example.ra.repository.ScheduleRepository;
import com.example.ra.service.CloudinaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

import static com.example.ra.model.entity.Bus.TypeSeat.*;

@Service
@RequiredArgsConstructor
public class ScheduleServiceImpl {

    private final ScheduleRepository scheduleRepository;
    private final BusRepository busRepository;
    private final CloudinaryService cloudinaryService;

    public List<Schedule> getAllSchedules() {
        return scheduleRepository.findAll();
    }

    public Schedule getScheduleById(Long id) {
        return scheduleRepository.findById(id).orElse(null);
    }

    public Schedule saveSchedule(Schedule schedule, MultipartFile file) throws IOException {
        if (file != null && !file.isEmpty()) {
            String imageUrl = cloudinaryService.uploadImage(file);
            schedule.setImage(imageUrl);
        }
        Bus bus = busRepository.findById(schedule.getBus().getId()).orElse(null);
        if (bus != null) {
            switch (bus.getTypeSeat()) {
                case STANDARD -> schedule.setPrice(50000.0);
                case VIP -> schedule.setPrice(70000.0);
                case LUXURY -> schedule.setPrice(90000.0);
            }
            schedule.setAvailableSeat(bus.getSeatQuantity());
        }
        return scheduleRepository.save(schedule);
    }

    public void deleteSchedule(Long id) {
        scheduleRepository.deleteById(id);
    }
}

