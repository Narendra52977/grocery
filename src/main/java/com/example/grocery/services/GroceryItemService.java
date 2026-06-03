package com.example.grocery.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.grocery.model.GroceryItemEntity;
import com.example.grocery.repository.GroceryItemRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class GroceryItemService {
    
    private final GroceryItemRepository groceryItemRepository;
    public List<GroceryItemEntity> getAllGroceryItems() {
        // Logic to retrieve all grocery items
        return groceryItemRepository.findAll();
    }
    public GroceryItemEntity createGroceryItem(String name, String category, double price, int quantity) {
        // Logic to create a new grocery item
        GroceryItemEntity groceryItem = new GroceryItemEntity();
        groceryItem.setName(name);
        groceryItem.setCategory(category);
        groceryItem.setPrice(price);
        groceryItem.setQuantity(quantity);
        return groceryItemRepository.save(groceryItem);
    }
    public GroceryItemEntity updateGroceryItem(Long id, String name, String category, double price, int quantity) {
        // Logic to update an existing grocery item
        GroceryItemEntity groceryItem = groceryItemRepository.findById(id).orElseThrow(() -> new RuntimeException("Grocery item not found"));
        groceryItem.setName(name);
        groceryItem.setCategory(category);
        groceryItem.setPrice(price);
        groceryItem.setQuantity(quantity);
        return groceryItemRepository.save(groceryItem);
    }
    public void deleteGroceryItem(Long id) {
        // Logic to delete a grocery item
        groceryItemRepository.deleteById(id);           
    }
}
