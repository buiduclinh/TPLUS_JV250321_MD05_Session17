package com.example.ra.service.impl;

import com.example.ra.model.entity.Booking;
import com.example.ra.model.entity.BookingStatus;
import com.example.ra.model.entity.Schedule;
import com.example.ra.repository.BookingRepository;
import com.example.ra.repository.ScheduleRepository;
import com.example.ra.service.BookingService;

import java.util.List;

public class BookingServiceImpl implements BookingService {
    private BookingRepository bookingRepository;
    private ScheduleRepository scheduleRepository;

    public Booking createBooking(Long scheduleId, String customerName, String phoneNumber, int quantity) {
        Schedule schedule = scheduleRepository.findById(scheduleId).orElseThrow();

        if (schedule.getAvailableSeat() < quantity) {
            throw new RuntimeException("Không đủ ghế trống!");
        }

        Booking booking = new Booking();
        booking.setCustomerName(customerName);
        booking.setPhoneNumber(phoneNumber);
        booking.setQuantity(quantity);
        booking.setStatus(BookingStatus.PENDING);

        booking.setTotalPrice(schedule.getPrice() * quantity);
        booking.setSchedule(schedule);

        schedule.setAvailableSeat(schedule.getAvailableSeat() - quantity);
        scheduleRepository.save(schedule);

        return bookingRepository.save(booking);
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking confirmBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElseThrow();
        booking.setStatus(BookingStatus.CONFIRMED);
        return bookingRepository.save(booking);
    }

    public Booking cancelBooking(Long id) {
        Booking booking = bookingRepository.findById(id).orElseThrow();
        booking.setStatus(BookingStatus.CANCELLED);

        Schedule schedule = booking.getSchedule();
        schedule.setAvailableSeat(schedule.getAvailableSeat() + booking.getQuantity());
        scheduleRepository.save(schedule);

        return bookingRepository.save(booking);
    }
}
