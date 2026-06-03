package com.example.grocery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.grocery.model.OrderEntity;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {

}
