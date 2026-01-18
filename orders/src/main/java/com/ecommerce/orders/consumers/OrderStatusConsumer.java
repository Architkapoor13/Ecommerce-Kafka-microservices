package com.ecommerce.orders.consumers;

import com.ecommerce.event.OrderStatusEvent;
import com.ecommerce.orders.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderStatusConsumer {
    private final OrderService orderService;

    @KafkaListener(topics = "order-status-topic")
    public void orderStatusConsumer(OrderStatusEvent orderStatusEvent){

        orderService.updateOrderStatus(orderStatusEvent);
    }
}
