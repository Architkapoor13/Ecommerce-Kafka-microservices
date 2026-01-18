package com.ecommerce.orders.services;

import com.ecommerce.event.OrderCreateEvent;
import com.ecommerce.event.OrderStatusEvent;
import com.ecommerce.orders.dtos.CreateOrderDto;
import com.ecommerce.orders.dtos.OrderStatusDto;
import com.ecommerce.orders.entities.OrderEntity;
import com.ecommerce.orders.enums.OrderStatus;
import com.ecommerce.orders.mappers.OrderMapper;
import com.ecommerce.orders.repositories.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final KafkaTemplate<Long, OrderCreateEvent> kafkaTemplate;
    private final ModelMapper modelMapper;

    @Value("${kafka.topics.order-created-topic}")
    private String orderCreatedTopic;

    public String createOrder(CreateOrderDto createOrderDto){
        OrderEntity order = orderMapper.toEntity(createOrderDto);
        OrderEntity savedOrder = orderRepository.save(order);
        OrderCreateEvent orderCreateEvent = modelMapper.map(savedOrder, OrderCreateEvent.class);
        kafkaTemplate.send(orderCreatedTopic, savedOrder.getId(), orderCreateEvent);
        return "order created Successfully!";
    }


    public void updateOrderStatus(OrderStatusEvent orderStatusEvent) {
        OrderStatusDto orderStatusDto = modelMapper.map(orderStatusEvent, OrderStatusDto.class);
        Long id = orderStatusDto.getOrderId();
        if(id == null) return;
        Optional<OrderEntity> orderEntity = orderRepository.findById(id);
        if(orderEntity.isEmpty()){
            log.info("no Order found with this orderId: {}", id);
            return;
        }
        OrderEntity order = orderEntity.get();

        order.setOrderStatus(OrderStatus.valueOf(orderStatusDto.getOrderStatus()));
        orderRepository.save(order);
    }
}
