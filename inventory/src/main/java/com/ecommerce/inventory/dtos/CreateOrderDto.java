package com.ecommerce.inventory.dtos;

import lombok.Data;

import java.util.List;

@Data
public class CreateOrderDto {

    private Long id;
    private List<OrderItemDto> items;
}
