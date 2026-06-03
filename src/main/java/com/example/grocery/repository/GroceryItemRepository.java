package com.example.grocery.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.grocery.model.GroceryItemEntity;

public interface GroceryItemRepository extends JpaRepository<GroceryItemEntity, Long> {
    
}
