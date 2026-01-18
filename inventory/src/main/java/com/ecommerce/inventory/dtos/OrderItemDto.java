package com.ecommerce.inventory.dtos;

import lombok.Data;

@Data
public class OrderItemDto {
    private String productName;
    private Double qty;
}
