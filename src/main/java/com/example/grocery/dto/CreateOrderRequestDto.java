package com.example.grocery.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOrderRequestDto {
    private Long customerId;
    private List<Long> groceryItemIds;
    
}
