package com.ecommerce.orders.mappers;

import com.ecommerce.orders.dtos.CreateOrderDto;
import com.ecommerce.orders.entities.OrderEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class OrderMapper {
    private final ModelMapper modelMapper;

    public OrderEntity toEntity(CreateOrderDto createOrderDto){
        OrderEntity order = modelMapper.map(createOrderDto, OrderEntity.class);

        if(order.getItems() != null){
            order.getItems().forEach(item -> item.setOrder(order));
        }
        return order;
    }

}
