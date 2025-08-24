package com.example.ra.service.impl;


import com.example.ra.model.entity.Customer;
import com.example.ra.repository.CustomerRepository;
import com.example.ra.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class CustomerServiceImpl implements CustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public Customer register(Customer customer) {
        if (customerRepository.findByUsername(customer.getUsername()).isPresent()) {
            throw new RuntimeException("Username đã tồn tại");
        }
        if (customerRepository.findByEmail(customer.getEmail()).isPresent()) {
            throw new RuntimeException("Email đã tồn tại");
        }
        customer.setRole(Customer.Role.USER);
        return customerRepository.save(customer);
    }

    @Override
    public Customer login(String username, String password) {
        Optional<Customer> opt = customerRepository.findByUsername(username);
        if (opt.isPresent()) {
            Customer customer = opt.get();
            if (customer.getPassword().equals(password)) {
                return customer;
            }
        }
        return null;
    }
}
