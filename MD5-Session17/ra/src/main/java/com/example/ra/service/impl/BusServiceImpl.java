package com.example.ra.service.impl;

import com.example.ra.model.entity.Bus;
import com.example.ra.repository.BusRepository;
import com.example.ra.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusServiceImpl implements BusService {
    @Autowired
    private BusRepository busRepository;

    public List<Bus> getAll() {
        return busRepository.findAll();
    }

    public Bus save(Bus bus) {
        return busRepository.save(bus);
    }

    public Bus findById(Long id) {
        return busRepository.findById(id).orElse(null);
    }

    public void delete(Long id) {
        busRepository.deleteById(id);
    }
}
