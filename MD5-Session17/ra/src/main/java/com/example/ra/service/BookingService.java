package com.example.ra.service;

import com.example.ra.model.entity.Booking;

import java.util.List;

public interface BookingService {
    Booking createBooking(Long scheduleId, String customerName, String phoneNumber, int quantity);
    List<Booking> getAllBookings();
    Booking confirmBooking(Long id);
    Booking cancelBooking(Long id);
}
