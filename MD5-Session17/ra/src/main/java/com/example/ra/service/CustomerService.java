package com.example.ra.service;

import com.example.ra.model.entity.Customer;

import java.util.Optional;

public interface CustomerService {
    Customer register(Customer customer);
    Customer login(String username, String password);
}
