package com.ecommerce.orders.dtos;

import lombok.Data;

@Data
public class OrderStatusDto {
    private String orderStatus;
    private Long orderId;
}
