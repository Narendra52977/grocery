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

import com.example.grocery.model.GroceryItemEntity;
import com.example.grocery.services.GroceryItemService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
public class GroceryItemController {
    private final GroceryItemService groceryItemService;

    @GetMapping("/items")
    public ResponseEntity<List<GroceryItemEntity>> getAllGroceryItems() {
        // Logic to retrieve all grocery items
        List<GroceryItemEntity> groceryItems = groceryItemService.getAllGroceryItems();
        return ResponseEntity.ok(groceryItems);
    }

    @PostMapping("/items")
    public ResponseEntity<GroceryItemEntity> createGroceryItem(@RequestBody GroceryItemEntity groceryItem) {
        // Logic to create a new grocery item
        GroceryItemEntity createdGroceryItem = groceryItemService.createGroceryItem(groceryItem.getName(),
                groceryItem.getCategory(), groceryItem.getPrice(), groceryItem.getQuantity());
        return ResponseEntity.ok(createdGroceryItem);
    }

    @PutMapping("/items/{id}")
    public ResponseEntity<GroceryItemEntity> updateGroceryItem(@PathVariable Long id,
            @RequestBody GroceryItemEntity groceryItem) {
        // Logic to update an existing grocery item
        // For simplicity, we are not implementing the update logic here
        GroceryItemEntity updatedGroceryItem = groceryItemService.updateGroceryItem(id, groceryItem.getName(),
                groceryItem.getCategory(), groceryItem.getPrice(), groceryItem.getQuantity());
        return ResponseEntity.ok(updatedGroceryItem); // Placeholder response
    }

    @DeleteMapping("/items/{id}")
    public ResponseEntity<Void> deleteGroceryItem(@PathVariable Long id) {
        // Logic to delete a grocery item
        // For simplicity, we are not implementing the delete logic here
        groceryItemService.deleteGroceryItem(id);
        return ResponseEntity.noContent().build(); // Placeholder response
    }

}
