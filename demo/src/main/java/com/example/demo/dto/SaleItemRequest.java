package com.example.inventory.dto;

import lombok.Data;

@Data
public class SaleItemRequest {
    private Long productId;
    private int qty;
}