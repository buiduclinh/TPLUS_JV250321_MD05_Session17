package com.example.ra.service;

import com.example.ra.model.entity.Bus;

import java.util.List;

public interface BusService {
    List<Bus> getAll();
    Bus save(Bus bus);
    Bus findById(Long id);
    void delete(Long id);
}
