package com.ecommerce.orders.dtos;

import lombok.Data;

@Data
public class OrderItemDto {
    private String productName;
    private Double qty;
}
