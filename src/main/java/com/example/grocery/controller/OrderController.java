package com.example.grocery.controller;

import java.sql.Date;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.grocery.dto.CreateOrderRequestDto;
import com.example.grocery.model.OrderEntity;
import com.example.grocery.services.OrderService;

import lombok.AllArgsConstructor;



@RestController
@AllArgsConstructor
public class OrderController {
    private final OrderService orderService;
    @GetMapping("/orders")
    public ResponseEntity<List<OrderEntity>> getAllOrders() {
        // Logic to retrieve all orders
        List<OrderEntity> orders = orderService.getAllOrders();
        return ResponseEntity.ok(orders);       
    }
    @PostMapping("/orders")
    public ResponseEntity<OrderEntity> createOrder(@RequestBody CreateOrderRequestDto order) {
        // Logic to create a new order
        OrderEntity createdOrder = orderService.createOrder(order.getCustomerId(), order.getGroceryItemIds(), new Date(System.currentTimeMillis()));
        return ResponseEntity.ok(createdOrder);         
    }

    @PutMapping("/orders/{id}")
    public ResponseEntity<OrderEntity> updateOrder(@PathVariable Long id, @RequestBody CreateOrderRequestDto order) {
        // Logic to update an existing order
        // For simplicity, we are not implementing the update logic here
        OrderEntity updatedOrder = orderService.updateOrder(id, order.getCustomerId(), order.getGroceryItemIds(), new Date(System.currentTimeMillis()));
        return ResponseEntity.ok(updatedOrder); // Placeholder response     
    }
    @DeleteMapping("/orders/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long id) {
        // Logic to delete an order     
        orderService.deleteOrder(id);
        return ResponseEntity.noContent().build(); // Placeholder response
    }
}
