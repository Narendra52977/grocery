package com.example.grocery.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.grocery.model.CustomerEntity;
import com.example.grocery.repository.CustomerRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CustomerService {
    
    private final CustomerRepository customerRepository;
    public List<CustomerEntity> getAllCustomers() {
        // Logic to retrieve all customers
        return customerRepository.findAll();
    }

    public CustomerEntity createCustomer(String name, String email, String phone, String address) {
        // Logic to create a new customer
        CustomerEntity customer = new CustomerEntity();
        customer.setName(name);
        customer.setEmail(email);
        customer.setPhone(phone);
        customer.setAddress(address);
        return customerRepository.save(customer);
    }

    public CustomerEntity updateCustomer(Long id, String name, String email, String phone, String address) {
        // Logic to update an existing customer
        CustomerEntity customer = customerRepository.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));
        customer.setName(name);
        customer.setEmail(email);
        customer.setPhone(phone);
        customer.setAddress(address);
        return customerRepository.save(customer);
    }

    public void deleteCustomer(Long id) {
        // Logic to delete a customer
        customerRepository.deleteById(id);
    }
}
