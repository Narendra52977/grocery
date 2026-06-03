package com.example.grocery.services;

import java.sql.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.grocery.model.CustomerEntity;
import com.example.grocery.model.GroceryItemEntity;
import com.example.grocery.model.OrderEntity;
import com.example.grocery.repository.CustomerRepository;
import com.example.grocery.repository.GroceryItemRepository;
import com.example.grocery.repository.OrderRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final GroceryItemRepository groceryItemRepository;
    private final CustomerRepository customerRepository;
    public List<OrderEntity> getAllOrders() {
        // Logic to retrieve all orders
        return orderRepository.findAll();
    }

    public OrderEntity createOrder(
            Long customerId,
            List<Long> groceryItemIds,
            Date orderDate) {

        CustomerEntity customer =
                customerRepository.findById(customerId)
                        .orElseThrow(() -> new RuntimeException("Customer not found"));

        List<GroceryItemEntity> groceryItems =
                groceryItemRepository.findAllById(groceryItemIds);

        double totalPrice = groceryItems.stream()
                .mapToDouble(item -> item.getPrice())
                .sum();

        OrderEntity order = new OrderEntity();

        order.setCustomer(customer);
        order.setGroceryItems(groceryItems);
        order.setOrderDate(orderDate);
        order.setTotalPrice(totalPrice);

        return orderRepository.save(order);
    }

    public OrderEntity updateOrder(
            Long orderId,
            Long customerId,
            List<Long> groceryItemIds,
            Date orderDate) {

        OrderEntity order =
                orderRepository.findById(orderId)
                        .orElseThrow(() -> new RuntimeException("Order not found"));

        CustomerEntity customer =
                customerRepository.findById(customerId)
                        .orElseThrow(() -> new RuntimeException("Customer not found"));

        List<GroceryItemEntity> groceryItems =
                groceryItemRepository.findAllById(groceryItemIds);

        double totalPrice = groceryItems.stream()
                .mapToDouble(item -> item.getQuantity() *item.getPrice())
                .sum();

        order.setCustomer(customer);
        order.setGroceryItems(groceryItems);
        order.setOrderDate(orderDate);
        order.setTotalPrice(totalPrice);

        return orderRepository.save(order);
    }

    public void deleteOrder(Long id) {
        // Logic to delete an order
        orderRepository.deleteById(id);
    }
}
