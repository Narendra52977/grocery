package com.example.grocery.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.grocery.model.CustomerEntity;
import com.example.grocery.services.CustomerService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class CustomerController {
    private final CustomerService customerService;

    @GetMapping("/customers")
    public ResponseEntity<List<CustomerEntity>> getAllCustomers() {
        // Logic to retrieve all customers
        List<CustomerEntity> customers = customerService.getAllCustomers();
        return ResponseEntity.ok(customers);
    }

    @PostMapping("/customers")
    public ResponseEntity<CustomerEntity> createCustomer(@RequestBody CustomerEntity customer) {
        // Logic to create a new customer
        CustomerEntity createdCustomer = customerService.createCustomer(customer.getName(), customer.getEmail(), customer.getPhone(), customer.getAddress());
        return ResponseEntity.ok(createdCustomer);
    }


    @PutMapping("/customers/{id}")
    public ResponseEntity<CustomerEntity> updateCustomer(@PathVariable Long id, @RequestBody CustomerEntity customer) {
        // Logic to update an existing customer
        // For simplicity, we are not implementing the update logic here
        CustomerEntity updatedCustomer = customerService.updateCustomer(id, customer.getName(), customer.getEmail(), customer.getPhone(), customer.getAddress());
        return ResponseEntity.ok(updatedCustomer); // Placeholder response     
    }

    @DeleteMapping("/customers/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        // Logic to delete a customer
        // For simplicity, we are not implementing the delete logic here
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build(); // Placeholder response      
    }

}
